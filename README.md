# Waiter Scheduling System - Technical Documentation

---

## Package: Business

### Class: BusinessContext
**Data:**
- `waiters` (List<Waiter>): A list containing all waiters available in the system.
- `events` (List<Event>): A list of all scheduled events.
- `venues` (List<Venue>): A list of all venues where events take place.

**Functions:**
- `getWaiters() -> List<Waiter>`: Returns the full list of waiters.
- `getEvents() -> List<Event>`: Returns the full list of events.
- `getVenues() -> List<Venue>`: Returns the full list of venues.
- `getWaiterById(int id) -> Waiter`: Takes an integer ID and returns the corresponding Waiter object.
- `getEventById(int id) -> Event`: Takes an integer ID and returns the corresponding Event object.
- `getVenueById(int id) -> Venue`: Takes an integer ID and returns the corresponding Venue object.
- `getNumberOfWaiters() -> int`: Returns the total amount of waiters in the system.
- `getNumberOfEvents() -> int`: Returns the total amount of events in the system.
- `addWaiter(Waiter w) -> void`: Takes a Waiter object and adds it to the list.
- `addEvent(Event e) -> void`: Takes an Event object and adds it to the list.
- `addVenue(Venue v) -> void`: Takes a Venue object and adds it to the list.
- `clearAll() -> void`: Clears all data inside the context.

### Class: Event
**Data:**
- `id` (int): Unique identifier for the event.
- `day` (int): The day of the month the event occurs.
- `shift` (int): The specific shift index (e.g. 0 for morning, 1 for evening).
- `venue` (Venue): The venue object where the event takes place.
- `requiredWaiters` (int): Total number of waiters required to work this event.
- `minExperienceLevel` (int): The minimum level of experience a waiter needs to work this event.

**Functions:**
- `getId() -> int`: Returns the event ID.
- `getDay() -> int`: Returns the event day.
- `getShift() -> int`: Returns the event shift.
- `getVenue() -> Venue`: Returns the venue object.
- `getRequiredWaiters() -> int`: Returns the number of required waiters.
- `getMinExperienceLevel() -> int`: Returns the minimum experience level.
- `conflictsWith(Event other) -> boolean`: Takes another Event object, and checks if it shares the identical day and shift. Returns true if they conflict.

### Class: MonthSchedule
**Data:**
- `assignments` (Map<Event, List<Waiter>>): A dictionary mapping a specific Event to the list of Waiters assigned to it.

**Functions:**
- `assignWaiterToEvent(Event event, Waiter waiter) -> void`: Takes an Event and a Waiter, and maps the waiter to that event.
- `removeWaiterFromEvent(Event event, Waiter waiter) -> void`: Removes specific Waiter from the specific Event's mapping.
- `getAssignedWaiters(Event event) -> List<Waiter>`: Takes an Event and returns the list of Waiters currently assigned to it.
- `getAssignments() -> Map<Event, List<Waiter>>`: Returns the entire dictionary map of all assignments.
- `getAssignedCount(Event event) -> int`: Returns the total number of waiters assigned to a specific event.
- `isWaiterAssignedToEvent(Event event, Waiter waiter) -> boolean`: Checks if a specific waiter is assigned to a specific event, returning true or false.
- `deepCopy() -> MonthSchedule`: Clones the entire schedule so it can be modified without altering the original.
- `countTotalAssignments() -> int`: Calculates and returns the sum of all waiters assigned across all events.
- `countAssignmentsForWaiter(Waiter waiter) -> int`: Calculates and returns how many total shifts a specific waiter has been assigned.
- `getEventsForWaiter(Waiter waiter) -> List<Event>`: Returns a list of all events a specific waiter is working.
- `hasConflict(Waiter waiter, Event event) -> boolean`: Checks if adding the waiter to this event would overlap with an event they are already working. Returns true if there is a conflict.

### Class: Venue
**Data:**
- `id` (int): Unique identifier representing the venue.
- `name` (String): The real-world name of the venue (e.g., "Jaffa").
- `capacity` (int): Maximum crowd capacity.
- `requiredExperienceLevel` (int): Required base experience to host events here.

**Functions:**
- `getId() -> int`: Returns venue ID.
- `getName() -> String`: Returns venue name.
- `getCapacity() -> int`: Returns venue capacity.
- `getRequiredExperienceLevel() -> int`: Returns experience limits.

### Class: Waiter
**Data:**
- `id` (int): Unique identifier representing the waiter.
- `name` (String): Full name of the waiter.
- `experienceLevel` (int): The waiter's professional experience tier.
- `availability` (boolean[][]): A 2D matrix storing true/false arrays for every day and shift they can work.
- `preferredVenue` (Venue): A venue object pointing to where the waiter prefers working.
- `maxShiftsPerMonth` (int): The ceiling cap on how many shifts they can handle monthly.
- `assignedShiftsCount` (int): Internal tracker for hours logged.

**Functions:**
- `getId() -> int`: Returns ID.
- `getName() -> String`: Returns name.
- `getExperienceLevel() -> int`: Returns experience level.
- `getAvailability() -> boolean[][]`: Returns the availability matrix.
- `getPreferredVenue() -> Venue`: Returns preferred venue.
- `getMaxShiftsPerMonth() -> int`: Returns shift cap.
- `getAssignedShiftsCount() -> int`: Returns current assigned shifts.
- `setAssignedShiftsCount(int assignedShiftsCount) -> void`: Replaces the current assigned shift count tracker.
- `incrementAssignedShifts() -> void`: Adds +1 to the shift count tracker.
- `setAvailability(boolean[][] availability) -> void`: Overwrites the waiter's schedule matrix.
- `isAvailable(int day, int shift) -> boolean`: Takes a day and shift index, cross-references the matrix, and returns true if the waiter is free.

---

## Package: Constraints

### Class: Constraint (Interface)
**Data:** None.
**Functions:**
- `isSatisfied(MonthSchedule schedule, BusinessContext context) -> boolean`: Evaluates if a given schedule passes this constraint's logic.
- `calculatePenalty(MonthSchedule schedule, BusinessContext context) -> int`: Evaluates how severely a schedule breaks this constraint and returns a numerical penalty.
- `getConstraintName() -> String`: Returns the label of the constraint.

### Class: AbstractConstraint
**Data:**
- `constraintName` (String): Name of the rule.
- `weight` (int): Multiplier indicating how heavily penalized breaking this rule should be.

**Functions:**
- `getConstraintName() -> String`: Gets the name.
- `getWeight() -> int`: Gets the penalty weight logic.

*(The following classes inherit the exact same function signatures from above)*

### Class: AvailabilityConstraint
**Data:** Inherits standard Constraint data.
**Functions:** Checks if any Waiters are mapped to Events during a day/shift they flagged as unavailable. Generates a massive penalty if broken.

### Class: ExperienceConstraint
**Data:** Inherits standard Constraint data.
**Functions:** Compares assigned Waiters' experience tiers against the Event's minimum required experience tier.

### Class: FairnessConstraint
**Data:** Inherits standard Constraint data.
**Functions:** Calculates the mathematical average amount of shifts granted to the Waiter pool. Generates a penalty for every Waiter whose assigned shift count severely deviates from the population average.

### Class: MinWaitersConstraint
**Data:** Inherits standard Constraint data.
**Functions:** Compares the Event's `requiredWaiters` variable against the actual amount of Waiters mapped to the event. Penalty scales exactly with how many spots are missing/overfilled.

### Class: NoDoubleShiftConstraint
**Data:** Inherits standard Constraint data.
**Functions:** Checks every single Waiter to see if they are assigned to two different events that report identical days and shifts.

---

## Package: GeneticAlgorithm

### Class: Chromosome
**Data:**
- `schedule` (MonthSchedule): The actual generated schedule representation this chromosome carries.

**Functions:**
- `getSchedule() -> MonthSchedule`: Returns the internal schedule.
- `setSchedule(MonthSchedule schedule) -> void`: Replaces internal schedule.
- `deepCopy() -> Chromosome`: Clones the chromosome fully to prevent memory reference leaks.

### Class: Individual
**Data:**
- `chromosome` (Chromosome): The chromosome wrapper.
- `fitness` (double): The mathematical fitness score of the chromosome (0.0 to 1.0) grading its success rate.

**Functions:**
- `getChromosome() -> Chromosome`: Gets the chromosome.
- `getFitness() -> double`: Gets the numerical fitness.
- `setFitness(double fitness) -> void`: Hard-sets the fitness score.
- `getSchedule() -> MonthSchedule`: Helper function bypassing the chromosome directly to the inner schedule.
- `deepCopy() -> Individual`: Clones the individual fully.

### Class: Population
**Data:**
- `individuals` (List<Individual>): The full list representing a generation pool.

**Functions:**
- `addIndividual(Individual individual) -> void`: Inserts a new individual to the pool.
- `getIndividuals() -> List<Individual>`: Gets list of all individuals.
- `size() -> int`: Returns pool size.
- `getBestIndividual() -> Individual`: Iterates through the pool looking for the highest fitness decimal and returns it.
- `getWorstIndividual() -> Individual`: Iterates through the pool looking for the lowest fitness decimal and returns it.
- `getAverageFitness() -> double`: Math operation calculating total generation fitness average.
- `sortByFitnessDescending() -> void`: Sorts the individuals array highest-to-lowest.

### Class: Fitness
**Data:**
- `constraints` (List<Constraint>): A list of every rule system loaded.

**Functions:**
- `calculateFitness(Individual individual, BusinessContext context) -> double`: Analyzes the Individual's schedule against context rules, maps the total penalty count into a fraction out of 1.0, and returns it.
- `calculateTotalPenalty(MonthSchedule schedule, BusinessContext context) -> int`: Returns a raw, massive integer penalty number generated by failing rule validations.

### Class: Selection (Interface)
**Data:** None.
**Functions:**
- `select(Population population) -> Individual`: Chooses exactly one Individual to live out of a massive population pool based on a programmed strategy.

### Class: TournamentSelection
**Data:**
- `tournamentSize` (int): Number of random competitors pulled per bracket.
- `random` (Random): A randomizing engine.

**Functions:**
- `select(Population population) -> Individual`: Plucks `tournamentSize` random schedules from the pool, analyzes them against each other, and returns the one with the single highest fitness.

### Class: Crossover (Interface)
**Data:** None.
**Functions:**
- `crossover(Chromosome parent1, Chromosome parent2, BusinessContext context) -> Chromosome`: Takes two winning parents and somehow mixes their data. Returns a brand new baby Chromosome.

### Class: EventCrossover
**Data:**
- `random` (Random): A randomizing engine.

**Functions:**
- `crossover(Chromosome parent1, Chromosome parent2, BusinessContext context) -> Chromosome`: Examines every event inside the context. Performs a 50/50 randomized coin-flip and adopts the Waiters from either parent 1 or parent 2 on a per-event basis.

### Class: Mutation (Interface)
**Data:** None.
**Functions:**
- `mutate(Chromosome chromosome, BusinessContext context) -> void`: Adds sudden noise/entropy to a Chromosome. 

### Class: SwapMutation
**Data:**
- `mutationRate` (double): Percentage chance any given event will undergo a random mutation.
- `random` (Random): A randomizing engine.

**Functions:**
- `mutate(Chromosome chromosome, BusinessContext context) -> void`: Rolls a dice on every event. If the dice lands on the mutation percentage, it forces an assigned Waiter out of the shift and randomly pulls a brand new Waiter from the context pool immediately into the shift.

### Class: GeneticEngine
**Data:**
- `context` (BusinessContext): Global database pool.
- `fitnessCalculator` (Fitness): Global penalty scoring engine.
- `selectionStrategy` (Selection): Strategy to select parents.
- `crossoverStrategy` (Crossover): Strategy to mate parents.
- `mutationStrategy` (Mutation): Strategy to add randomness.
- `populationSize` (int): How many schedules per generation.
- `maxGenerations` (int): Maximum generations before the engine gives up.
- `crossoverRate` (double): Chance of mating.
- `mutationRate` (double): Chance of mutation.
- `random` (Random): A randomizer.

**Functions:**
- `run() -> Individual`: The core loop. Handles initiating population, executing Generation 0 to X bounds, selecting, breeding, mutating, and tracking highest ever score. Returns the highest Individual ever tracked.
- `initializePopulation() -> Population`: Fills out an array with `populationSize` quantity of completely randomized garbage schedules.
- `createRandomSchedule() -> MonthSchedule`: Iterates entirely at random down a shift to randomly assign Waiters to required slots.
- `evaluatePopulation(Population population) -> void`: Triggers the fitness calculations looping across all individuals.
- `createNextGeneration(Population currentPopulation) -> Population`: Handpicks the best from the current population ("Elitism") and then systematically breeds tournament winners together until the offspring cap is met.

---

## Regular Files (Root)

### Class: LoadData
**Data:** None.
**Functions:**
- `load() -> BusinessContext`: Connects to DataBaseBusiness internally. Fires 4 separate SQL lookups mapping Waiters, Events, Venues, and Availability Arrays. Packages it all together into an instantiated `BusinessContext` which is returned.

### Class: Main
**Data:** None.
**Functions:**
- `main(String[] args) -> void`: The execution entry point. Bootstraps Data, constraints array, instantiates all strategies with custom rate configurations, then injects them into `GeneticEngine`, triggering `.run()`. Prints out final logs.

### Class: DataBaseBusiness
**Data:** None (Static interface).
**Functions:**
- `getConnection() -> Connection`: Simply executes DriverManager requests attempting to ping the SQL Server locally hosted on `(localdb)`.

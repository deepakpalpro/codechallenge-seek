 ## Code Flow - TrafficCounterApp

### Application Overview
`TrafficCounterApp` is the main entry point that reads traffic records from a file and generates traffic statistics through a series of processors.

### Execution Flow

```
┌─────────────────────────────────────────────────────────────┐
│                  TrafficCounterApp.main()                   │
└─────────────────────────────────────────────────────────────┘
                            ↓
                 ┌──────────────────────┐
                 │ Validate Arguments   │
                 │ (file path required) │
                 └──────────────────────┘
                            ↓
                 ┌──────────────────────┐
                 │  Read Traffic File   │
                 │  (TrafficRecordFile  │
                 │   Reader.read())     │
                 └──────────────────────┘
                            ↓
         ┌──────────────────────────────────────┐
         │   Process Data Through Pipeline      │
         └──────────────────────────────────────┘
         ↓              ↓              ↓           ↓
    ┌────────┐   ┌──────────┐   ┌──────────┐  ┌────────┐
    │ Total  │   │  Daily   │   │  Top 3   │  │Lowest  │
    │ Cars   │   │  Totals  │   │Half-Hour │  │3-Hour  │
    │ Count  │   │          │   │Periods   │  │Window  │
    └────────┘   └──────────┘   └──────────┘  └────────┘
         ↓              ↓              ↓           ↓
    ┌────────────────────────────────────────────────────┐
    │            Output Results to Console               │
    └────────────────────────────────────────────────────┘
```

### Processing Steps

#### 1. **Input Validation**
- Checks if a file path argument is provided via command line
- Exits with error log if no file is provided

#### 2. **File Reading**
- Uses `TrafficRecordFileReader.read(filepath)` to load traffic records
- Returns a collection of traffic record objects

#### 3. **Processor Pipeline**

| Step | Processor | Output | Purpose |
|------|-----------|--------|---------|
| A | `GetTotalCarsProcessor` | Integer | Total count of all cars |
| B | `GetDailyTotalCarsProcessor` | Map<Day, Integer> | Sum of cars per day |
| C | `GetTop3HalfHoursProcessor` | List<TrafficRecord> | 3 highest traffic half-hour periods |
| D | `TrafficWindowProcessor` | Window | Lowest traffic 3-hour period |

#### 4. **Output**
Results are printed to console in the following format:
```
Total cars: [count]

Daily Total cars:
[Day] [count]
[Day] [count]
...

Top 3 half hours:
[DateTime] [count]
[DateTime] [count]
[DateTime] [count]

Lowest 3 hour period:
Total [total_count]
[DateTime] [count]
[DateTime] [count]
[DateTime] [count]
```

#### 5. **Error Handling**
- All exceptions are caught and logged using SLF4J
- Application logs errors without crashing

### Dependencies
- **org.dpk.app.reader.TrafficRecordFileReader** - File I/O operations
- **org.dpk.app.processor.GetTotalCarsProcessor** - Total calculation
- **org.dpk.app.processor.GetDailyTotalCarsProcessor** - Daily aggregation
- **org.dpk.app.processor.GetTop3HalfHoursProcessor** - Top periods extraction
- **org.dpk.app.processor.TrafficWindowProcessor** - Window analysis
- **SLF4J Logger** - Logging framework
 
 ./gradlew run --args=/Users/deepakpal/dev-space/code-challenge/seek/trafficrecords.txt
 ./gradlew test
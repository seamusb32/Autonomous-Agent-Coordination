# Autonomous Agent Coordination

Java implementation of PHC and Boltzmann Q-Learning agents for strategic coordination in grid-based environments.

## Project Structure

```
Autonomous-Agent-Coordination/
├── src/
│   ├── agents/              # Agent implementations
│   │   ├── Wolf.java        # Base agent interface
│   │   ├── RandomWolf.java  # Random strategy implementation
│   │   └── PackWolf.java    # Pack-based coordination (PHC algorithm)
│   └── simulation/           # Simulation and environment
│       └── Wolves.java      # Main simulation engine and grid management
├── tests/                    # Unit tests
├── docs/                     # Documentation
├── pom.xml                   # Maven build configuration
└── .gitignore
```

## Building the Project

Using Maven:
```bash
mvn clean compile
```

## Running Tests

```bash
mvn test
```

## Key Components

### Agents (`src/agents/`)
- **Wolf**: Interface defining agent behavior
- **RandomWolf**: Agent with random movement strategy
- **PackWolf**: Agent implementing pack-based coordination logic

### Simulation (`src/simulation/`)
- **Wolves**: Core simulation engine managing grid state, agent movements, and prey capture logic

## Future Enhancements

- [ ] Boltzmann Q-Learning implementation
- [ ] PHC (Potential Hierarchical Clustering) algorithm refinements
- [ ] Performance metrics and analysis tools
- [ ] Visualization improvements
- [ ] Configuration system for simulation parameters

## License

MIT License - See LICENSE file for details

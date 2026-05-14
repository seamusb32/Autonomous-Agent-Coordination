# Architecture Documentation

## Design Overview

The Autonomous Agent Coordination project implements multi-agent systems where wolves coordinate to capture prey in a grid-based environment.

## Agent Architecture

### Wolf Interface
All agents implement the `Wolf` interface, which defines:
- `moveAll()`: Allows diagonal movement (returns array of row/col deltas)
- `moveLim()`: Restricted to cardinal directions (returns direction code)

### Agent Implementations

#### PackWolf
Implements pack-based coordination with three phases:
1. **Pack Formation**: Wolves move toward each other until within PACK_RADIUS
2. **Hunting**: All wolves pursue the nearest visible prey
3. **Exploration**: Pack maintains cohesion using shared drift direction

## Simulation Engine (Wolves.java)

### Key Methods
- `tick()`: Main simulation loop updating agent positions and prey capture state
- `getWolfViewW()`: Returns visible wolves relative to a given wolf
- `getWolfViewP()`: Returns visible prey relative to a given wolf
- `captured()`: Checks if prey is surrounded (min_surround wolves adjacent)

### Grid System
- **Odd numbers**: Wolf IDs (1, 3, 5, ...)
- **Even numbers**: Prey IDs (2, 4, 6, ...)
- **Zero**: Empty cells
- **Wrapping**: Grid wraps at edges (toroidal topology)

## Configuration Parameters

- `numWolves`: Number of agents in simulation
- `numPreys`: Number of prey entities
- `visibility`: Manhattan distance for prey detection
- `minCaptured`: Victory condition (number of prey to capture)
- `min_surround`: Number of wolves needed to capture a prey
- `PACK_RADIUS`: Distance threshold for pack cohesion
- `DRIFT_DURATION`: Ticks to maintain shared drift direction

## Future Algorithm Implementations

### Boltzmann Q-Learning
- Probabilistic action selection based on learned Q-values
- Temperature parameter controls exploration vs exploitation

### PHC (Potential Hierarchical Clustering)
- Hierarchical clustering of agent behaviors
- Enables emergent leader-follower dynamics

## Distance Calculations

The system uses Manhattan (taxicab) distance with toroidal wrapping:
- Wraps at grid boundaries
- Considers shortest path across wrapped edges
- Used for visibility and pack cohesion checks

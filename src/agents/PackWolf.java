package agents;

import java.util.List;
import java.util.Random;

public class PackWolf implements Wolf {

    // How close wolves should be (Manhattan distance) to be considered "linked up" as a pack
    private static final int PACK_RADIUS = 2;

    // Shared drift direction and timer so the whole pack tends to move together when exploring
    private static int[] driftDir = new int[]{0, 0};
    private static int driftTimer = 0;
    private static final int DRIFT_DURATION = 10;

    private final Random rand = new Random();

    @Override
    public int[] moveAll(List<int[]> wolvesSight, List<int[]> preysSight) {
        int[] myMove = new int[]{0, 0};

        // Decay shared drift timer
        if (driftTimer > 0) {
            driftTimer--;
            if (driftTimer == 0) {
                driftDir[0] = 0;
                driftDir[1] = 0;
            }
        }

        // Pack Formation Phase: if we see other wolves and we're not yet close to them,
        // move toward the nearest wolf so that all wolves quickly link up.
        if (!wolvesSight.isEmpty()) {
            int[] nearestWolf = findNearest(wolvesSight);
            int dist = Math.abs(nearestWolf[0]) + Math.abs(nearestWolf[1]);

            if (dist > PACK_RADIUS) {
                // Move one step toward the nearest wolf.
                // nearestWolf is (myRow - otherRow, myCol - otherCol),
                // so we need to move in the opposite direction of the sign.
                myMove[0] = -(int) Math.signum(nearestWolf[0]);
                myMove[1] = -(int) Math.signum(nearestWolf[1]);
                return myMove;
            }
        }

        // Hunting Phase: once we're roughly linked up (or see no other wolves),
        // all wolves use the same "hunter" logic toward the closest visible prey.
        if (!preysSight.isEmpty()) {
            int[] target = findNearest(preysSight); // (wolfRow - preyRow, wolfCol - preyCol)
            myMove[0] = -(int) Math.signum(target[0]);
            myMove[1] = -(int) Math.signum(target[1]);
            return myMove;
        }

        // Exploration Phase: no prey in sight.
        // If we still see other wolves, keep the pack together, but when already close,
        // move the whole pack in a common drift direction so it explores more widely.
        if (!wolvesSight.isEmpty()) {
            int[] nearestWolf = findNearest(wolvesSight);
            int dist = Math.abs(nearestWolf[0]) + Math.abs(nearestWolf[1]);

            if (dist > PACK_RADIUS) {
                // Too far from the pack: move toward the nearest wolf.
                myMove[0] = -(int) Math.signum(nearestWolf[0]);
                myMove[1] = -(int) Math.signum(nearestWolf[1]);
            } else {
                // Already close to pack: follow or establish a shared drift direction.
                if (driftDir[0] == 0 && driftDir[1] == 0 || driftTimer == 0) {
                    // Pick a new non-zero drift direction for the whole pack
                    int dx, dy;
                    do {
                        dx = rand.nextInt(3) - 1;
                        dy = rand.nextInt(3) - 1;
                    } while (dx == 0 && dy == 0);
                    driftDir[0] = dx;
                    driftDir[1] = dy;
                    driftTimer = DRIFT_DURATION;
                }
                myMove[0] = driftDir[0];
                myMove[1] = driftDir[1];
            }
            return myMove;
        }

        // No wolves and no prey in sight: simple random scouting
        myMove[0] = rand.nextInt(3) - 1;
        myMove[1] = rand.nextInt(3) - 1;
        return myMove;
    }

    // Helper method: find the closest coordinate from the list.
    private int[] findNearest(List<int[]> objects) {
        int[] best = objects.get(0);
        double bestDist = Double.MAX_VALUE;

        for (int[] obj : objects) {
            double dist = Math.pow(obj[0], 2) + Math.pow(obj[1], 2);
            if (dist < bestDist) {
                bestDist = dist;
                best = obj;
            }
        }
        return best;
    }

    // We don't use limited-movement mode in this setup
    @Override
    public int moveLim(List<int[]> wolvesSight, List<int[]> preysSight) {
        return 0;
    }
}

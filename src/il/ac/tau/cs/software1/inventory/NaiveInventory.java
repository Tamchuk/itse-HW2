package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] mCollectibles;
	private int mCollectibleCount;

	public NaiveInventory() {
		mCollectibles = new Collectible[INITIAL_CAPACITY];
		mCollectibleCount = 0;
	}

	// Double the collectible array, so we have enough space for new collectibles
	private void extendCollectibles() {
		Collectible[] tmpCollectibles = new Collectible[mCollectibles.length * 2];
		for (int i = 0; i < mCollectibleCount; i++) {
			tmpCollectibles[i] = mCollectibles[i];
		}
		mCollectibles = tmpCollectibles;
	}

	@Override
	public void collect(Collectible collectible) {
		if (mCollectibleCount == mCollectibles.length) {
			extendCollectibles();
		}

		mCollectibles[mCollectibleCount] = collectible;
		mCollectibleCount++;
	}

	@Override
	public float getTotalWeight() {
		float total = 0;
		for (int i = 0; i < mCollectibleCount; i++) {
			total += mCollectibles[i].getWeight();
		}

		return total;
	}

	@Override
	public int getCurrentCount() {
		return mCollectibleCount;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return mCollectibles;
	}
}

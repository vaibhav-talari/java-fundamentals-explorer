package org.java17.explorer;

import jdk.incubator.vector.FloatVector;
import jdk.incubator.vector.VectorSpecies;

public class VectorComputationExample {
	private static final VectorSpecies<Float> SPECIES = FloatVector.SPECIES_PREFERRED;

	public static void main(String[] args) {
		int size = 1_000_000;
		float[] a = new float[size];
		float[] b = new float[size];
		float[] c1 = new float[size];
		float[] c2 = new float[size];

		// Initialize test data
		for (int i = 0; i < size; i++) {
			a[i] = i * 1.0f;
			b[i] = 2.0f;
		}

		VectorComputationExample vme = new VectorComputationExample();

		// --- Run vector computation ---
		long start = System.nanoTime();
		vme.newVectorComputation(a, b, c1);
		long vectorTime = System.nanoTime() - start;

		// --- Run normal computation ---
		start = System.nanoTime();
		vme.commonVectorComputation(a, b, c2);
		long normalTime = System.nanoTime() - start;

		// Verify correctness for a few samples
		for (int i = 0; i < 10; i++) {
			System.out.println(a[i] + " * " + b[i] + " = " + c1[i]);
		}

		System.out.printf("%nVector time: %.2f ms%n", vectorTime / 1_000_000.0);
		System.out.printf("Normal time: %.2f ms%n", normalTime / 1_000_000.0);
	}

	public void newVectorComputation(float[] a, float[] b, float[] c) {
		for (var i = 0; i < a.length; i += SPECIES.length()) {
			var m = SPECIES.indexInRange(i, a.length);
			var va = FloatVector.fromArray(SPECIES, a, i, m);
			var vb = FloatVector.fromArray(SPECIES, b, i, m);
			var vc = va.mul(vb);
			vc.intoArray(c, i, m);
		}
	}

	public void commonVectorComputation(float[] a, float[] b, float[] c) {
		for (var i = 0; i < a.length; i++) {
			c[i] = a[i] * b[i];
		}
	}

}

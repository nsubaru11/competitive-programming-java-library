package unit.util;

import java.util.*;

import org.junit.jupiter.api.*;

import lib.util.*;

import static org.junit.jupiter.api.Assertions.*;

final class DiceTest {

	private static int[] faces(final Dice d) {
		return new int[]{d.u(), d.d(), d.f(), d.b(), d.l(), d.r()};
	}

	@Nested
	class Construction {

		@Test
		void defaultAndExplicitFaces() {
			assertArrayEquals(new int[]{1, 6, 3, 4, 2, 5}, faces(new Dice()));
			assertArrayEquals(new int[]{10, 20, 30, 40, 50, 60}, faces(new Dice(10, 20, 30, 40, 50, 60)));
			assertArrayEquals(new int[]{10, 20, 30, 40, 50, 60}, new Dice(10, 20, 30, 40, 50, 60).dice(), "上、下、前、後、左、右の順");
		}

		@Test
		void fromUpAndFront() {
			assertArrayEquals(faces(new Dice()), faces(new Dice(1, 3)));
			final Set<List<Integer>> seen = new HashSet<>();
			for (int up = 1; up <= 6; up++) {
				for (int front = 1; front <= 6; front++) {
					if (up == front || up + front == 7) continue;
					final Dice d = new Dice(up, front);
					assertEquals(up, d.u());
					assertEquals(front, d.f());
					assertEquals(7, d.u() + d.d());
					assertEquals(7, d.f() + d.b());
					assertEquals(7, d.l() + d.r());
					assertEquals(Set.of(1, 2, 3, 4, 5, 6), Set.of(d.u(), d.d(), d.f(), d.b(), d.l(), d.r()));
					seen.add(List.of(d.u(), d.d(), d.f(), d.b(), d.l(), d.r()));
				}
			}
			assertEquals(24, seen.size(), "24通りの向きがすべて異なる");
			// 回転で得られる向きと一致する（鏡像ではない）
			final Dice e = new Dice();
			e.rotateUR();
			assertArrayEquals(faces(e), faces(new Dice(e.u(), e.f())));
			e.rotateFL();
			e.rotateUB();
			assertArrayEquals(faces(e), faces(new Dice(e.u(), e.f())));
		}
	}

	@Nested
	class Transformation {

		@Test
		void rotateUpToRight() {
			final Dice d = new Dice(1, 6, 3, 4, 2, 5);
			d.rotateUR();
			assertEquals(1, d.r(), "上面が右面へ");
			assertEquals(2, d.u(), "左面が上面へ");
			assertEquals(6, d.l());
			assertEquals(5, d.d());
			assertEquals(3, d.f(), "前後は変わらない");
			assertEquals(4, d.b());
		}

		@Test
		void rotateFrontToRight() {
			final Dice d = new Dice(1, 6, 3, 4, 2, 5);
			d.rotateFR();
			assertEquals(3, d.r(), "前面が右面へ");
			assertEquals(2, d.f());
			assertEquals(4, d.l());
			assertEquals(5, d.b());
			assertEquals(1, d.u(), "上下は変わらない");
			assertEquals(6, d.d());
		}

		@Test
		void rotateUpToFront() {
			final Dice d = new Dice(1, 6, 3, 4, 2, 5);
			d.rotateUF();
			assertEquals(1, d.f(), "上面が前面へ");
			assertEquals(4, d.u());
			assertEquals(6, d.b());
			assertEquals(3, d.d());
			assertEquals(2, d.l(), "左右は変わらない");
			assertEquals(5, d.r());
		}

		@Test
		void inverseRotations() {
			final Dice d = new Dice(1, 6, 3, 4, 2, 5);
			d.rotateUL();
			assertEquals(1, d.l(), "上面が左面へ");
			assertEquals(5, d.u(), "右面が上面へ");
			assertEquals(6, d.r());
			assertEquals(2, d.d());
			d.rotateUR();
			assertArrayEquals(faces(new Dice()), faces(d));

			d.rotateFL();
			assertEquals(3, d.l(), "前面が左面へ");
			assertEquals(5, d.f());
			assertEquals(4, d.r());
			assertEquals(2, d.b());
			d.rotateFR();
			assertArrayEquals(faces(new Dice()), faces(d));

			d.rotateUB();
			assertEquals(1, d.b(), "上面が後面へ");
			assertEquals(3, d.u());
			assertEquals(6, d.f());
			assertEquals(4, d.d());
			d.rotateUF();
			assertArrayEquals(faces(new Dice()), faces(d));

			d.rotateFU();
			assertEquals(3, d.u(), "前面が上面へ");
			d.rotateUF();
			assertArrayEquals(faces(new Dice()), faces(d));
		}

		@Test
		void rollByDirectionVector() {
			final Dice a = new Dice();
			final Dice b = new Dice();
			a.roll(0, 1);
			b.rotateUR();
			assertArrayEquals(faces(b), faces(a));
			a.roll(0, -1);
			assertArrayEquals(faces(new Dice()), faces(a), "右へ転がして左へ戻す");
			a.roll(1, 0);
			assertEquals(1, a.f(), "前へ転がすと上面が前面へ");
			a.roll(-1, 0);
			assertArrayEquals(faces(new Dice()), faces(a));
			a.roll(0, 0);
			assertArrayEquals(faces(new Dice()), faces(a), "零ベクトルは動かない");
		}

		@Test
		void fourRotationsAreIdentityAndOppositeFacesStayOpposite() {
			final Random random = new Random(1);
			final Dice d = new Dice();
			for (int t = 0; t < 200; t++) {
				switch (random.nextInt(3)) {
					case 0 -> d.rotateUR();
					case 1 -> d.rotateFR();
					default -> d.rotateUF();
				}
				assertEquals(7, d.u() + d.d());
				assertEquals(7, d.f() + d.b());
				assertEquals(7, d.l() + d.r());
				assertEquals(Set.of(1, 2, 3, 4, 5, 6), Set.of(d.u(), d.d(), d.f(), d.b(), d.l(), d.r()));
			}
			final Dice e = new Dice();
			for (int k = 0; k < 4; k++) e.rotateUR();
			for (int k = 0; k < 4; k++) e.rotateFR();
			for (int k = 0; k < 4; k++) e.rotateUF();
			assertArrayEquals(faces(new Dice()), faces(e));
		}
	}
}

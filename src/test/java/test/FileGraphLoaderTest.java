package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.pathfinder.FileGraphLoader;
import software.ulpgc.pathfinder.GraphContainer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FileGraphLoaderTest {
	@TempDir
	Path folder;

	@Test
	void testLoadsNodesAndWeights() throws IOException {
		var graph = load("A,B,1.5", "B,C,2.0");
		assertEquals(List.of("A", "B", "C"), graph.shortestPathBetween("A", "C"));
		assertEquals(3.5, graph.pathWeightBetween("A", "C"));
	}

	@Test
	void testIgnoresLineWithMissingFields() throws IOException {
		var graph = load("A,X", "A,B,1.0");
		assertEquals(1.0, graph.pathWeightBetween("A", "B"));
		assertThrows(IllegalArgumentException.class, () -> graph.shortestPathBetween("A", "X"));
	}

	@Test
	void testIgnoresLineWithInvalidWeight() throws IOException {
		var graph = load("A,X,heavy", "A,B,1.0");
		assertEquals(1.0, graph.pathWeightBetween("A", "B"));
		assertThrows(IllegalArgumentException.class, () -> graph.shortestPathBetween("A", "X"));
	}

	@Test
	void testFailsWhenFileDoesNotExist() {
		var loader = new FileGraphLoader(folder.resolve("missing.csv").toFile());
		assertThrows(IOException.class, loader::load);
	}

	private GraphContainer load(String... lines) throws IOException {
		var file = Files.write(folder.resolve("graph.csv"), List.of(lines));
		return new FileGraphLoader(file.toFile()).load();
	}
}

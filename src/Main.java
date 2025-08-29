
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String inputFile = "C:\\Users\\Darth Vader\\OneDrive - Technical University of Sofia\\Desktop\\tree.txt";
        String outputFile = "C:\\Users\\Darth Vader\\OneDrive - Technical University of Sofia\\Desktop\\output.txt";

        Map<Integer, Integer> parent = new HashMap<>();
        Map<Integer, List<Integer>> children = new HashMap<>();
        Set<Integer> allIds = new HashSet<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            String line = br.readLine();
            while (line != null) {
                if (line.isBlank()) {
                    line = br.readLine();
                    continue;
                }
                String[] p = line.split(",");
                int id = Integer.parseInt(p[0].trim());
                int par = Integer.parseInt(p[1].trim());

                allIds.add(id);
                parent.put(id, par);
                children.computeIfAbsent(par, k -> new ArrayList<>()).add(id);
                children.computeIfAbsent(id, k -> new ArrayList<>());
                line = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }

        Map<Integer, Integer> depth = new HashMap<>();
        int root = 1;
        depth.put(root, 0);

        Queue<Integer> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            int cur = q.poll();
            int d = depth.get(cur);
            for (int ch : children.get(cur)) {
                depth.put(ch, d + 1);
                q.add(ch);
            }
        }

        List<Integer> result = new ArrayList<>();
        for (int id : allIds) {
            List<Integer> ch = children.get(id);
            if (ch == null || ch.isEmpty()) continue;
            boolean allLeaf = true;
            for (int c : ch) {
                if (!children.get(c).isEmpty()) {
                    allLeaf = false;
                    break;
                }
            }
            if (allLeaf){
                result.add(id);
            }
        }

        result.sort((a, b) -> Integer.compare(b, a));

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile));
            for (int id : result) {
                bw.write(id + "," + depth.get(id));
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
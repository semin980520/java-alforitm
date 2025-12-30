package A3bfs;

import java.util.*;
// 이차원배열의 최단거리 : 게임 맵 최단거리 - 프로그래머스
// 비노드형식의 거리문제 : 숨바꼭질(1697) - 백준
public class A04그외유형 {
    public static void main(String[] args) {
        int[][] maps = { {1, 0, 1, 1, 1},
                {1, 0, 1, 0, 1},
                {1, 0, 1, 1, 1},
                {1, 1, 1, 0, 1},
                {0, 0, 0, 0, 1}};

        int a = maps.length;
        int b = maps[0].length;

        boolean[][] visited = new boolean[a][b];
        int[][] dist = new int[a][b];

        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{0, 0});
        visited[0][0] = true;
        dist[0][0]= 1;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!queue.isEmpty()){
            int[] cur = queue.poll();
            int x = cur[0];
            int y = cur[1];

            for (int i = 0; i < 4; i++){
                int nx = x + dx[i];
                int ny = y + dy[i];


                if (nx >= 0 && ny >= 0 && nx < a && ny < b){
                    if (!visited[nx][ny] && maps[nx][ny] == 1){
                        visited[nx][ny] =true;
                        dist[nx][ny] = dist[x][y] + 1;
                        queue.add(new int[]{nx,ny} );
                    }

                    }
                }
            }
        int answer = dist[a -1][b-1] == 0 ? -1 : dist[a-1][b-1];
        System.out.println(answer);
        }
    }


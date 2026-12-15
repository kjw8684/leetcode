class Solution {
      public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> answer = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (land[r][c] != 1) {
                    continue;
                }

                // (r, c)는 새 그룹의 왼쪽 위 꼭짓점
                int r2 = r;
                int c2 = c;
                while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                     r2++;
                }
                while (c2 + 1 < n && land[r][c2 + 1] == 1) {
                    c2++;
                }

                // 그룹 안쪽을 전부 0으로 지워서 중복 검사 방지
                for (int i = r; i <= r2; i++) {
                    for (int j = c; j <= c2; j++) {
                        land[i][j] = 0;
                    }
                }

                answer.add(new int[]{r, c, r2, c2});
            }
        }

        return answer.toArray(new int[0][]);
    }
}

  
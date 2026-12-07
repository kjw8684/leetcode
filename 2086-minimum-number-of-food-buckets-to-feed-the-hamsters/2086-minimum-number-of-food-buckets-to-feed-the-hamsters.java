class Solution {
      public int minimumBuckets(String hamsters) {
          int bucket = 0;
          char[] street = hamsters.toCharArray();
          int n = street.length;

          for (int i = 0; i < n; i++) {
              if (street[i] != 'H') continue;
              if (i > 0 && street[i - 1] == 'B') continue;

              if (i + 1 < n && street[i + 1] == '.') {
                  street[i + 1] = 'B'; // 오른쪽 우선
              } else if (i > 0 && street[i - 1] == '.') {
                  street[i - 1] = 'B';
              } else {
                  return -1;
              }
              bucket++;
          }

          return bucket;
      }
  }
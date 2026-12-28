class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int diff[] = new int[n + 1];

        // Mark existing bulb coverage using difference array
        for(int i = 0; i < n; i++) {
            if(lights[i] > 0) {
                int s = Math.max(0, i - lights[i]);
                int e = Math.min(n - 1, i + lights[i]);

                diff[s]++;
                diff[e + 1]--;
            }
        }

        // Construct illumination array
        int illuminate[] = new int[n];
        int active = 0;

        for(int i = 0; i < n; i++) {
            active += diff[i];
            illuminate[i] = active > 0 ? 1 : 0;
        }

        // Greedily install additional bulbs
        int count = 0;
        int i = 0;

        while(i < n) {

            if(illuminate[i] == 1) {
                i++;
                continue;
            }

            int pos = Math.min(n - 1, i + 1);
            int e = Math.min(n - 1, pos + 1);

            count++;

            i = e + 1;
        }

        return count;
    }
}
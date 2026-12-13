class Solution {
    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);
        int allowedSkill = skill[0] + skill[skill.length - 1];
        long chemistry = 0;

        int i = 0, j = skill.length - 1;
        while(i < j) {
            if(skill[i] + skill[j] != allowedSkill) return -1;
            chemistry += skill[i] * skill[j];
            i++;
            j--;
        }

        return chemistry;
    }
}
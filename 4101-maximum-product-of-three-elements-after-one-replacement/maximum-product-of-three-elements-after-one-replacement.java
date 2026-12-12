class Solution {
    public long maxProduct(int[] nums) {
        return IntStream.of(nums).map(Math::abs).sorted().skip(nums.length - 2)
            .asLongStream().reduce(100_000, (p, x) -> p * x);
    }
}
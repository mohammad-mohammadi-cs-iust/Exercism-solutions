public class Lasagna {
    
        public int expectedMinutesInOven() {
            return 40;
        }
    
        public int remainingMinutesInOven(int minutsHasBeenInOven) {
            return this.expectedMinutesInOven() - minutsHasBeenInOven;
        }
    
        public int preparationTimeInMinutes(int layers) {
            return layers * 2;
        }
    
        public int totalTimeInMinutes(int layers,int minutesHasBeenInOven) {
            return this.preparationTimeInMinutes(layers) + minutesHasBeenInOven;
        }
}

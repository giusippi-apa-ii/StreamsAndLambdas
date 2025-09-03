interface RaceService {

	void startRace(Horse[] healthyHorses, int raceDistance);

	void countdown();

	int generateSpeed(Horse horse, int raceRound);

	void displayResults(List<Horse> finishedHorses);

}
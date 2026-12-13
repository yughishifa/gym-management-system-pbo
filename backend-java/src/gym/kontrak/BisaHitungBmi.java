package gym.kontrak;

import gym.model.BmiRecord;

public interface BisaHitungBmi {
    BmiRecord hitungBmi(String bmiId, double beratKg, double tinggiCm);
}
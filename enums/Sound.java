package enums;
public enum Sound {
    SCREAM { //крик 
        @Override
        public String toString() {
            return "ААААААА";
        }
    },

    VIBRATION,
    BELS, //колокола/бубенцы
    NEUTRAL,
    LAUGH, //смех
    CRY, //плач
    AGGRESSION,
    SLURPING //чавканье
    /*
    SCREAM, //крик
    VIBRATION,
    BELS, //колокола/бубенцы
    NEUTRAL,
    LAUGH, //смех
    CRY, //плач
    AGGRESSION,
    SLURPING //чавканье
    */
}

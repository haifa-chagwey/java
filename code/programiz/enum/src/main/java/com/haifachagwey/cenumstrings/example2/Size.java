package com.haifachagwey.cenumstrings.example2;

//enum Size {
//    SMALL, MEDIUM, LARGE, EXTRALARGE
//}

enum Size {
    SMALL {
        // overriding toString() for SMALL
        public String toString() {
            return "The size is small.";
        }
    },

    MEDIUM {
        // overriding toString() for MEDIUM
        public String toString() {
            return "The size is medium.";
        }
    };
//    Note: We cannot override the name() method. It is because the name() method is final.
}

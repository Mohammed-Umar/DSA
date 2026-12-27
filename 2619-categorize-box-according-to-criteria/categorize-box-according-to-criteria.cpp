class Solution {
public:
    string categorizeBox(int length, int width, int height, int mass) {
        long long volume = 1LL * length * width * height;
        int b_flag = 0;

        // Dimensions check
        if(length >= 10000 || width >= 10000 || height >= 10000 || volume >= 1000000000) {
            b_flag = 1;
        }

        // Mass check
        int m_flag = 0;
        if(mass >= 100) {
            m_flag = 1;
        }

        if(b_flag && m_flag) return "Both";
        else if(b_flag && !m_flag) return "Bulky";
        else if(!b_flag && m_flag) return "Heavy";
        else {
            return "Neither";
        }

    }
};
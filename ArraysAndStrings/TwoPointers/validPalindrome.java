class validPalindrome{}
        public boolean isPalindrome(String s) {
                String res = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();//remove all non alphanumeric characters
                        int l = 0;//left pointer
                                int r = res.length() - 1;//right pointer
                                        while (l < r) {
                                                    if (res.charAt(l) != res.charAt(r)) return false;//a mismatch throws false
                                                                l++;
                                                                            r--;
                                                                                    }
                                                                                            return true;
                                                                                                }
                                                                                                }
}
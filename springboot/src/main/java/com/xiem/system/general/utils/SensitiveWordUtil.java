package com.xiem.system.general.utils;

import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * 敏感词过滤工具类 (DFA算法)
 */
public class SensitiveWordUtil {

    private static Map<Object, Object> sensitiveWordMap = null;

    // 默认的敏感词库（实际项目中应从数据库加载，此处为演示预设部分词汇）
    private static final Set<String> DEFAULT_SENSITIVE_WORDS = new HashSet<>();
    static {
        DEFAULT_SENSITIVE_WORDS.add("台独");
        DEFAULT_SENSITIVE_WORDS.add("藏独");
        DEFAULT_SENSITIVE_WORDS.add("法轮功");
        DEFAULT_SENSITIVE_WORDS.add("暴力");
        DEFAULT_SENSITIVE_WORDS.add("色情");
        DEFAULT_SENSITIVE_WORDS.add("赌博");
        DEFAULT_SENSITIVE_WORDS.add("反党");
        DEFAULT_SENSITIVE_WORDS.add("暴恐");
        DEFAULT_SENSITIVE_WORDS.add("辱华");
        initSensitiveWordMap(DEFAULT_SENSITIVE_WORDS);
    }

    /**
     * 初始化敏感词库，构建DFA算法模型
     */
    @SuppressWarnings("unchecked")
    public static void initSensitiveWordMap(Set<String> sensitiveWordSet) {
        sensitiveWordMap = new HashMap<>(sensitiveWordSet.size());
        String key;
        Map<Object, Object> nowMap;
        Map<Object, Object> newWorMap;
        
        for (String s : sensitiveWordSet) {
            key = s;
            nowMap = sensitiveWordMap;
            for (int i = 0; i < key.length(); i++) {
                char keyChar = key.charAt(i);
                Object wordMap = nowMap.get(keyChar);
                if (wordMap != null) {
                    nowMap = (Map<Object, Object>) wordMap;
                } else {
                    newWorMap = new HashMap<>();
                    newWorMap.put("isEnd", "0");
                    nowMap.put(keyChar, newWorMap);
                    nowMap = newWorMap;
                }
                if (i == key.length() - 1) {
                    nowMap.put("isEnd", "1");
                }
            }
        }
    }

    /**
     * 判断文字是否包含敏感字符
     */
    public static boolean containsSensitiveWord(String txt) {
        if (txt == null || txt.isEmpty()) {
            return false;
        }
        for (int i = 0; i < txt.length(); i++) {
            int matchFlag = checkSensitiveWord(txt, i);
            if (matchFlag > 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * 替换敏感字字符
     */
    public static String replaceSensitiveWord(String txt, String replaceChar) {
        if (txt == null || txt.isEmpty()) {
            return txt;
        }
        String resultTxt = txt;
        for (int i = 0; i < txt.length(); i++) {
            int matchFlag = checkSensitiveWord(txt, i);
            if (matchFlag > 0) {
                String subString = txt.substring(i, i + matchFlag);
                String replaceString = getReplaceChars(replaceChar, matchFlag);
                resultTxt = resultTxt.replaceAll(Pattern.quote(subString), replaceString);
                i = i + matchFlag - 1;
            }
        }
        return resultTxt;
    }

    public static final class Match {
        private final String word;
        private final int start;
        private final int end;

        public Match(String word, int start, int end) {
            this.word = word;
            this.start = start;
            this.end = end;
        }

        public String getWord() {
            return word;
        }

        public int getStart() {
            return start;
        }

        public int getEnd() {
            return end;
        }
    }

    public static Set<String> getSensitiveWordSet(String txt) {
        if (txt == null || txt.isEmpty()) {
            return Collections.emptySet();
        }
        Set<String> result = new HashSet<>();
        List<Match> matches = getSensitiveWordMatches(txt);
        for (Match match : matches) {
            result.add(match.getWord());
        }
        return result;
    }

    public static List<Match> getSensitiveWordMatches(String txt) {
        if (txt == null || txt.isEmpty()) {
            return Collections.emptyList();
        }
        List<Match> result = new ArrayList<>();
        for (int i = 0; i < txt.length(); i++) {
            int matchFlag = checkSensitiveWord(txt, i);
            if (matchFlag > 0) {
                String subString = txt.substring(i, i + matchFlag);
                result.add(new Match(subString, i, i + matchFlag));
                i = i + matchFlag - 1;
            }
        }
        return result;
    }

    public static String highlightSensitiveWord(String txt, String left, String right) {
        if (txt == null || txt.isEmpty()) {
            return txt;
        }
        List<Match> matches = getSensitiveWordMatches(txt);
        if (matches.isEmpty()) {
            return txt;
        }
        StringBuilder sb = new StringBuilder();
        int cursor = 0;
        for (Match match : matches) {
            int start = match.getStart();
            int end = match.getEnd();
            if (start < cursor) {
                continue;
            }
            if (start > cursor) {
                sb.append(txt, cursor, start);
            }
            sb.append(left).append(match.getWord()).append(right);
            cursor = end;
        }
        if (cursor < txt.length()) {
            sb.append(txt.substring(cursor));
        }
        return sb.toString();
    }

    private static String getReplaceChars(String replaceChar, int length) {
        StringBuilder resultReplace = new StringBuilder(replaceChar);
        for (int i = 1; i < length; i++) {
            resultReplace.append(replaceChar);
        }
        return resultReplace.toString();
    }

    /**
     * 检查敏感词数量
     */
    @SuppressWarnings("unchecked")
    private static int checkSensitiveWord(String txt, int beginIndex) {
        int matchFlag = 0;
        int lastMatchLen = 0;
        char word;
        Map<Object, Object> nowMap = sensitiveWordMap;
        for (int i = beginIndex; i < txt.length(); i++) {
            word = txt.charAt(i);
            nowMap = (Map<Object, Object>) nowMap.get(word);
            if (nowMap != null) {
                matchFlag++;
                if ("1".equals(nowMap.get("isEnd"))) {
                    lastMatchLen = matchFlag;
                }
            } else {
                break;
            }
        }
        if (lastMatchLen < 2) {
            return 0;
        }
        return lastMatchLen;
    }
}

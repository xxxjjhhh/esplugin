package com.devyummi.plugin.token_filter.chosung;

import org.apache.lucene.analysis.TokenFilter;
import org.apache.lucene.analysis.TokenStream;
import org.apache.lucene.analysis.tokenattributes.CharTermAttribute;

import java.io.IOException;

public class ChosungTokenFilter extends TokenFilter {

    // 초성 판단
    // https://youtu.be/dR8Z5BQysIE
    //
    // 한글 유니코드 (가, 0xAC00) 를 시작으로 가, 까, 나, 다는 각 21 * 28 개의 유니코드 단위로 넘어감
    // 이유는 초성 "ㄱ" 에 대한 중성 X 종성 이 588개임
    //
    // 초성 리스트를 만듬 ㄱ~ㅎ "ㄱ" 은 인덱스 0
    //
    // 사용자로 부터 한글 단어를 받음 "난"
    // 이후 기본 한글 스타트 값인 "가"로 빼줌 "난 - 가"
    // 그 값에 대해 유닛 값인 21*28로 나눔 (난 - 가) / 21*28
    // 그럼 인덱스 값이 2 인 "ㄴ"이 나옴

    private final CharTermAttribute termAttr = addAttribute(CharTermAttribute.class);

    private static final char[] CHOSUNG = {
            'ㄱ','ㄲ','ㄴ','ㄷ','ㄸ','ㄹ','ㅁ','ㅂ','ㅃ','ㅅ',
            'ㅆ','ㅇ','ㅈ','ㅉ','ㅊ','ㅋ','ㅌ','ㅍ','ㅎ'
    };
    private static final int HANGUL_BASE = 0xAC00;
    private static final int CHOSUNG_UNIT = 21 * 28;

    public ChosungTokenFilter(TokenStream input) {
        super(input);
    }

    @Override
    public boolean incrementToken() throws IOException {

        if (!input.incrementToken()) return false;

        char[] buffer = termAttr.buffer();
        int length = termAttr.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {

            char c = buffer[i];

            if (isCompleteHangul(c)) {

                int sIndex = c - HANGUL_BASE;
                int chosungIndex = sIndex / CHOSUNG_UNIT;

                if (chosungIndex >= 0 && chosungIndex < CHOSUNG.length) {
                    sb.append(CHOSUNG[chosungIndex]);
                } else {
                    sb.append(c);
                }
            } else if (isChosung(c)) {
                sb.append(c);
            } else {
                sb.append(c);
            }
        }

        String newTerm = sb.toString();
        termAttr.setEmpty();
        termAttr.append(newTerm);
        return true;
    }

    // 한글인지 판단
    private boolean isCompleteHangul(char c) {
        return c >= 0xAC00 && c <= 0xD7A3;
    }

    // 이미 초성인 경우 판단
    private boolean isChosung(char c) {
        for (char ch : CHOSUNG) {
            if (ch == c) return true;
        }
        return false;
    }

}

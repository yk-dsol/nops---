package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 定間隔計測表示応答電文抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public abstract class AbstractRegIntMeasDispReplyMsgBO extends
    AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractRegIntMeasDispReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] Ｃ／Ｓ間電文定間隔計測表示パッケージより外部からの継承を禁止します。</p>
     * @param requestMessage 定間隔計測表示要求電文
     */
    AbstractRegIntMeasDispReplyMsgBO(
        AbstractRegIntMeasDispReqMsgBO requestMessage) {

        super(requestMessage);
    }

    /**
     * <p>[概 要] オブジェクトの配列の文字列表現を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param valuename オブジェクトの配列名
     * @param obj オブジェクトの配列
     * @return オブジェクトの配列の文字列表現
     */
    protected static String arrayToString(String valuename, Object[] obj) {

        return AbstractRegIntMeasDispReqMsgBO.arrayToString(valuename, obj);
    }

    /**
     * <p>[概 要] int 配列の文字列表現を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param valuename int 配列名
     * @param intarray int 配列
     * @return int 配列の文字列表現
     */
    protected static String arrayToString(String valuename, int[] intarray) {

        return AbstractRegIntMeasDispReqMsgBO
            .arrayToString(valuename, intarray);
    }

    /**
     * <p>[概 要] フィールド値の配列で length が 0 のフィールド値のインスタンスに null を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public abstract void setNull();
}

/*
 * $Log: AbstractRegIntMeasDispReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
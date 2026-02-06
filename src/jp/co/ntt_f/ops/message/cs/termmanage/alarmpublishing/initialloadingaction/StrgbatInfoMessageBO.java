package jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction;

import jp.co.ntt_f.ops.message.cs.common.AbstractAreaAlarmBO;

/**
 * <p>[概 要] 蓄電池情報電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @see AbstractAreaAlarmBO
 */
public final class StrgbatInfoMessageBO extends AbstractAreaAlarmBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StrgbatInfoMessageBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 蓄電池情報電文の電文IDです。
     */
    public static final String MESSAGE_ID = "AB0033";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public StrgbatInfoMessageBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.getBilListToString());

        return new String(sb);

    }

}

/*
 * $Log: StrgbatInfoMessageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
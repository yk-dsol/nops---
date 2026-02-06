package jp.co.ntt_f.ops.monitoring.common.message.group;

import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;

/**
 * <p>[概 要] 警報情報（基板異常）を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 通信SV、監視SV間で使用できません。
 *            共通作業情報以外の個別の setter メソッドを定義しています。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class EditSubstrtTrblAlarmInfoBO extends AbstractEditAlarmInfoGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EditSubstrtTrblAlarmInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EditSubstrtTrblAlarmInfoBO() {
        super();
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        sb.append(super.toString());
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: EditSubstrtTrblAlarmInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

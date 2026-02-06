package jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact;

import jp.co.ntt_f.ops.client.support.support.supportcontact.common.AbstractTransmissionInfo;

/**
 * <p>[概 要] メール送信画面の画面受取パラメータ項目の送信情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/23 CWK2-0145 SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 森 美也子　初版
 */
public class MailTransmissionInfo extends AbstractTransmissionInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MailTransmissionInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());

        return sb.toString();
    }

}

/*
 * $Log: MailTransmissionInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

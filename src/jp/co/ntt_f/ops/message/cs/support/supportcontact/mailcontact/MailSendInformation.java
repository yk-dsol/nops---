package jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact;

import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.AbstractSendInformation;

/**
 * <p>[概 要] メール送信で登録対象となる警報ＩＤと対応基本ＩＤを保持します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/11 CWK2-0145 SI4 新規作成。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/11 辻本 雅章 CWK2-0145 SI4 故障対応により新規作成
 */
public class MailSendInformation extends AbstractSendInformation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MailSendInformation.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] デフォルトコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MailSendInformation() {
        super();
    }

    /**
     * <p>[概 要] 警報ＩＤ、対応基本ＩＤを指定してインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ataiouId 対応基本ＩＤ
     * @param akeihouId 警報ＩＤ
     */
    public MailSendInformation(long ataiouId, long akeihouId) {
        super(ataiouId, akeihouId);
    }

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
 * $Log: MailSendInformation.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

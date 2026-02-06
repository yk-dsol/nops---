package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 対応基本情報の登録（警報ＩＤ契機）用ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/11 CWK2-0145 SI4 新規作成</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/11 辻本 雅章 CWK2-0145 SI4 対応により新規作成
 */
public class SupportBasicEntryFromKeihoReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicEntryFromKeihoReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキスト情報にこのリクエスト情報を格納する時のキー値です。
     */
    public static final String CONTEXT_KEY = "SupportBasicEntryFromKeihoReqBO";

    /**
     * 自社名称です。
     */
    private String jisya = null;

    /**
     * 自部門名称です。
     */
    private String jiBmn = null;

    /**
     * 対応者名称です。
     */
    private String taiouNm = null;

    /**
     * 発行者ブロック支店ＣＤです。
     */
    private int haSitenCd = NullValueConstants.INT_NULL;

    /**
     * 発行者ユーザ区分ＣＤです。
     */
    private int haUserKbnCd = NullValueConstants.INT_NULL;

    /**
     * 警報ＩＤです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportBasicEntryFromKeihoReqBO() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message Ｃ／Ｓメッセージ
     */
    public SupportBasicEntryFromKeihoReqBO(AbstractCsMessage message) {
        super(message);
    }

    /**
     * <p>[概 要] 自社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 自社名称
     */
    public void setJisya(String value) {
        jisya = value;
    }

    /**
     * <p>[概 要] 自社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自社名称
     */
    public String getJisya() {
        return jisya;
    }

    /**
     * <p>[概 要] 自部門名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自部門名称
     */
    public String getJiBmn() {
        return jiBmn;
    }

    /**
     * <p>[概 要] 自部門名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJiBmn 自部門名称
     */
    public void setJiBmn(String newJiBmn) {
        jiBmn = newJiBmn;
    }

    /**
     * <p>[概 要] 対応者名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応者名称
     */
    public String getTaiouNm() {
        return taiouNm;
    }

    /**
     * <p>[概 要] 対応者名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNm 対応者名称
     */
    public void setTaiouNm(String newTaiouNm) {
        taiouNm = newTaiouNm;
    }

    /**
     * <p>[概 要] 発行者ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者ブロック支店ＣＤ
     */
    public int getHaSitenCd() {
        return haSitenCd;
    }

    /**
     * <p>[概 要] 発行者ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHaSitenCd 発行者ブロック支店ＣＤ
     */
    public void setHaSitenCd(int newHaSitenCd) {
        haSitenCd = newHaSitenCd;
    }

    /**
     * <p>[概 要] 発行者ユーザ区分ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者ユーザ区分ＣＤ
     */
    public int getHaUserKbnCd() {
        return haUserKbnCd;
    }

    /**
     * <p>[概 要] 発行者ユーザ区分ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHaUserKbnCd 発行者ユーザ区分ＣＤ
     */
    public void setHaUserKbnCd(int newHaUserKbnCd) {
        haUserKbnCd = newHaUserKbnCd;
    }

    /**
     * <p>[概 要] 警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ＩＤ
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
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
        sb.append("keihoId = ");
        sb.append(keihoId);
        sb.append(", jisya = ");
        sb.append(jisya);
        sb.append(", jiBmn = ");
        sb.append(jiBmn);
        sb.append(", taiouNm = ");
        sb.append(taiouNm);
        sb.append(", haSitenCd = ");
        sb.append(haSitenCd);
        sb.append(", haUserKbnCd = ");
        sb.append(haUserKbnCd);

        return sb.toString();

    }
}

/*
 * $Log: SupportBasicEntryFromKeihoReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
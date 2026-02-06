package jp.co.ntt_f.ops.operation.rmi.supportinfoentry;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;

/**
 * <p>[概 要] 対応情報完了／削除要求パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public final class ReqSupportInfoEndDelete
        extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqSupportInfoEndDelete.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 対応情報要求種別ＣＤです。
     */
    private String reqSbtCd;

    /**
     * 対応基本情報数です。
     */
    private String taiouInfoNum;

    /**
     * 対応基本ＩＤです。
     */
    private String[] taiouId;

    /**
     * 対応履歴情報数です。
     */
    private String taiouRInfoNum;

    /**
     * 対応履歴ＩＤです。
     */
    private String[] taiouRid;

    /**
     * 会社名（対応完了）です。
     */
    private String taiouEndKnm;

    /**
     * 部署名（対応完了）です。
     */
    private String taiouEndBnm;

    /**
     * 担当者名（対応完了）です。
     */
    private String taiouEndNm;

    /**
     * 更新者ユーザ区分です。
     */
    private String updUserkbnCd;

    /**
     * 更新者ブロック支店ＣＤです。
     */
    private String updSitenCd;

    /**
     * <p>[概 要] 対応情報要求種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応情報要求種別ＣＤ
     */
    public void setReqSbtCd(String value) {
        reqSbtCd = value;
    }

    /**
     * <p>[概 要] 対応基本情報数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応基本情報数
     */
    public void setTaiouInfoNum(String value) {
        taiouInfoNum = value;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応基本ＩＤ
     */
    public void setTaiouId(String[] value) {
        taiouId = value;
    }

    /**
     * <p>[概 要] 対応履歴情報数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応履歴情報数
     */
    public void setTaiouRInfoNum(String value) {
        taiouRInfoNum = value;
    }

    /**
     * <p>[概 要] 対応履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応履歴ＩＤ
     */
    public void setTaiouRid(String[] value) {
        taiouRid = value;
    }

    /**
     * <p>[概 要] 会社名（対応完了）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 会社名（対応完了）
     */
    public void setTaiouEndKnm(String value) {
        taiouEndKnm = value;
    }

    /**
     * <p>[概 要] 部署名（対応完了）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 部署名（対応完了）
     */
    public void setTaiouEndBnm(String value) {
        taiouEndBnm = value;
    }

    /**
     * <p>[概 要] 担当者名（対応完了）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 担当者名（対応完了）
     */
    public void setTaiouEndNm(String value) {
        taiouEndNm = value;
    }

    /**
     * <p>[概 要] 更新者ユーザ区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 更新者ユーザ区分
     */
    public void setUpdUserkbnCd(String value) {
        updUserkbnCd = value;
    }

    /**
     * <p>[概 要] 更新者ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 更新者ブロック支店ＣＤ
     */
    public void setUpdSitenCd(String value) {
        updSitenCd = value;
    }

    /**
     * <p>[概 要] 対応情報要求種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応情報要求種別ＣＤ
     */
    public String getReqSbtCd() {
        return reqSbtCd;
    }

    /**
     * <p>[概 要] 対応基本情報数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本情報数
     */
    public String getTaiouInfoNum() {
        return taiouInfoNum;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ＩＤ
     */
    public String[] getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応履歴情報数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴情報数
     */
    public String getTaiouRInfoNum() {
        return taiouRInfoNum;
    }

    /**
     * <p>[概 要] 対応履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ＩＤ
     */
    public String[] getTaiouRid() {
        return taiouRid;
    }

    /**
     * <p>[概 要] 会社名（対応完了）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社名（対応完了）
     */
    public String getTaiouEndKnm() {
        return taiouEndKnm;
    }

    /**
     * <p>[概 要] 部署名（対応完了）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署名（対応完了）
     */
    public String getTaiouEndBnm() {
        return taiouEndBnm;
    }

    /**
     * <p>[概 要] 担当者名（対応完了）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 担当者名（対応完了）
     */
    public String getTaiouEndNm() {
        return taiouEndNm;
    }

    /**
     * <p>[概 要] 更新者ユーザ区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新者ユーザ区分
     */
    public String getUpdUserkbnCd() {
        return updUserkbnCd;
    }

    /**
     * <p>[概 要] 更新者ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新者ブロック支店ＣＤ
     */
    public String getUpdSitenCd() {
        return updSitenCd;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     * 書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", reqSbtCd = ");
        sb.append(reqSbtCd);
        sb.append(", taiouInfoNum = ");
        sb.append(taiouInfoNum);
        if (taiouId == null) {
            sb.append(", taiouId = null");
        } else {
            for (int i = 0; i < taiouId.length; i++) {
                sb.append(", taiouId[" + i + "]");
                sb.append(taiouId[i]);

            }
        }
        sb.append(", taiouRInfoNum = ");
        sb.append(taiouRInfoNum);
        if (taiouRid == null) {
            sb.append(", taiouRid = null");
        } else {
            for (int i = 0; i < taiouRid.length; i++) {
                sb.append(", taiouRid[" + i + "]");
                sb.append(taiouRid[i]);

            }
        }
        sb.append(", taiouEndBnm = ");
        sb.append(taiouEndBnm);
        sb.append(", taiouEndKnm = ");
        sb.append(taiouEndKnm);
        sb.append(", taiouEndNm = ");
        sb.append(taiouEndNm);
        sb.append(", updUserkbnCd = ");
        sb.append(updUserkbnCd);
        sb.append(", updSitenCd = ");
        sb.append(updSitenCd);

        return new String(sb);

    }

}

/*
 * $Log: ReqSupportInfoEndDelete.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

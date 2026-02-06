package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.substrttrbl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 基板異常情報検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class SubstrtTrblSelectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SubstrtTrblSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです。
     */
    public static final String MESSAGE_KEY = "SubstrtTrblSelectBO";

    /**
     * 基板異常ＣＤです。
     */
    private short kibanCd;

    /**
     * 基板異常名称です。
     */
    private String kibanNm;

    /**
     * 警報種別ＣＤです。
     */
    private short keihousbtCd;

    /**
     * 警報識別ＣＤです。
     */
    private byte keihoSibtCd;

    /**
     * 警報識別詳細ＣＤです。
     */
    private byte keihoSistCd;

    /**
     * 停電マスクフラグです。
     */
    private byte tidenmskFlg;

    /**
     * 警報マスクフラグです。
     */
    private byte keihoMskFlg;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SubstrtTrblSelectBO() {
        super();
    }

    /**
     * <p>[概 要]基板異常CDを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 基板異常CD
     */
    public short getKibanCd() {
        return kibanCd;
    }

    /**
     * <p>[概 要]基板異常名称を返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 基板異常名称
     */
    public String getKibanNm() {
        return kibanNm;
    }

    /**
     * <p>[概 要]警報種別CDを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public short getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要]警報識別CDを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public byte getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要]警報識別詳細CDを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    public byte getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要]停電マスクフラグを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクフラグ
     */
    public byte getTidenmskFlg() {
        return tidenmskFlg;
    }

    /**
     * <p>[概 要]警報マスクフラグを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクフラグ
     */
    public byte getKeihoMskFlg() {
        return keihoMskFlg;
    }

    /**
     * <p>[概 要]警報種別名称を返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return keihousbtNm;
    }

    /**
     * <p>[概 要]基板異常CDを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKibanCd 基板異常CD
     */
    public void setKibanCd(short newKibanCd) {
        this.kibanCd = newKibanCd;
    }

    /**
     * <p>[概 要]基板異常名称を設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKibanNm 基板異常名称
     */
    public void setKibanNm(String newKibanNm) {
        this.kibanNm = newKibanNm;
    }

    /**
     * <p>[概 要]警報種別CDを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(short newKeihousbtCd) {
        this.keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要]警報識別CDを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    public void setKeihoSibtCd(byte newKeihoSibtCd) {
        this.keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要]警報識別詳細CDを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細CD
     */
    public void setKeihoSistCd(byte newKeihoSistCd) {
        this.keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要]停電マスクフラグを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskFlg 停電マスクフラグ
     */
    public void setTidenmskFlg(byte newTidenmskFlg) {
        this.tidenmskFlg = newTidenmskFlg;
    }

    /**
     * <p>[概 要]警報マスクフラグを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskFlg 警報マスクフラグ
     */
    public void setKeihoMskFlg(byte newKeihoMskFlg) {
        this.keihoMskFlg = newKeihoMskFlg;
    }

    /**
     * <p>[概 要]警報種別名称を設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {
        this.keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("KibanCd = ");
        sb.append(kibanCd);

        sb.append(", KibanNm = ");
        sb.append(kibanNm);

        sb.append(", KeihousbtCd = ");
        sb.append(keihousbtCd);

        sb.append(", KeihoSibtCd = ");
        sb.append(keihoSibtCd);

        sb.append(", KeihoSistCd = ");
        sb.append(keihoSistCd);

        sb.append(", TidenmskFlg = ");
        sb.append(tidenmskFlg);

        sb.append(", KeihoMskFlg = ");
        sb.append(keihoMskFlg);

        sb.append(", KeihousbtNm = ");
        sb.append(keihousbtNm);

        return sb.toString();
    }
}

/*
 * $Log: SubstrtTrblSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

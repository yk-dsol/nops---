package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 検索結果の各項目値を格納します。</p>
 * <p>[詳 細] 計測端子の有無チェックで使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2012/04/02 II-V1-5-3 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/04/02 京谷 和浩 初版
 */
final class KeisokuGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeisokuGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測内容ＣＤです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 監視上限しきい値対象フラグです。
     */
    private byte knUpFlg = NullValueConstants.BYTE_NULL;

    /**
     * 監視上限しきい値警報種別ＣＤです。
     */
    private short knUpKeihouSbtCd = NullValueConstants.SHORT_NULL;

    /**
     * 監視下限しきい値対象フラグです。
     */
    private byte knDnFlg = NullValueConstants.BYTE_NULL;;

    /**
     * 監視下限しきい値警報種別ＣＤです。
     */
    private short knDnKeihouSbtCd = NullValueConstants.SHORT_NULL;

    /**
     * 保全上限しきい値対象フラグです。
     */
    private byte hzUpFlg = NullValueConstants.BYTE_NULL;

    /**
     * 保全上限しきい値警報種別ＣＤです。
     */
    private short hzUpFlgKeihouSbtCd = NullValueConstants.SHORT_NULL;

    /**
     * 保全下限しきい値対象フラグです。
     */
    private byte hzDnFlg = NullValueConstants.BYTE_NULL;

    /**
     * 保全下限しきい値警報種別ＣＤです。
     */
    private short hzDnFlgKeihouSbtCd = NullValueConstants.SHORT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeisokuGetBO() {
        super();
    }

    /**
     * <p>[概 要] 計測内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容ＣＤ
     */
    public int getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容ＣＤ
     */
    public void setKeisokuCd(int newKeisokuCd) {
        this.keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 監視上限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値対象フラグ
     */
    public byte getKnUpFlg() {
        return knUpFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpFlg 監視上限しきい値対象フラグ
     */
    public void setKnUpFlg(byte newKnUpFlg) {
        this.knUpFlg = newKnUpFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値警報種別ＣＤ
     */
    public short getKnUpKeihouSbtCd() {
        return knUpKeihouSbtCd;
    }

    /**
     * <p>[概 要] 監視上限しきい値警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpKeihouSbtCd 監視上限しきい値警報種別ＣＤ
     */
    public void setKnUpKeihouSbtCd(short newKnUpKeihouSbtCd) {
        this.knUpKeihouSbtCd = newKnUpKeihouSbtCd;
    }

    /**
     * <p>[概 要] 監視下限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値対象フラグ
     */
    public byte getKnDnFlg() {
        return knDnFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnFlg 監視下限しきい値対象フラグ
     */
    public void setKnDnFlg(byte newKnDnFlg) {
        this.knDnFlg = newKnDnFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値警報種別ＣＤ
     */
    public short getKnDnKeihouSbtCd() {
        return knDnKeihouSbtCd;
    }

    /**
     * <p>[概 要] 監視下限しきい値警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnKeihouSbtCd 監視下限しきい値警報種別ＣＤ
     */
    public void setKnDnKeihouSbtCd(short newKnDnKeihouSbtCd) {
        this.knDnKeihouSbtCd = newKnDnKeihouSbtCd;
    }

    /**
     * <p>[概 要] 保全上限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値対象フラグ
     */
    public byte getHzUpFlg() {
        return hzUpFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpFlg 保全上限しきい値対象フラグ
     */
    public void setHzUpFlg(byte newHzUpFlg) {
        this.hzUpFlg = newHzUpFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値警報種別ＣＤ
     */
    public short getHzUpFlgKeihouSbtCd() {
        return hzUpFlgKeihouSbtCd;
    }

    /**
     * <p>[概 要] 保全上限しきい値警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpFlgKeihouSbtCd 保全上限しきい値警報種別ＣＤ
     */
    public void setHzUpFlgKeihouSbtCd(short newHzUpFlgKeihouSbtCd) {
        this.hzUpFlgKeihouSbtCd = newHzUpFlgKeihouSbtCd;
    }

    /**
     * <p>[概 要] 保全下限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値対象フラグ
     */
    public byte getHzDnFlg() {
        return hzDnFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnFlg 保全下限しきい値対象フラグ
     */
    public void setHzDnFlg(byte newHzDnFlg) {
        this.hzDnFlg = newHzDnFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値警報種別ＣＤ
     */
    public short getHzDnFlgKeihouSbtCd() {
        return hzDnFlgKeihouSbtCd;
    }

    /**
     * <p>[概 要] 保全下限しきい値警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnFlgKeihouSbtCd 保全下限しきい値警報種別ＣＤ
     */
    public void setHzDnFlgKeihouSbtCd(short newHzDnFlgKeihouSbtCd) {
        this.hzDnFlgKeihouSbtCd = newHzDnFlgKeihouSbtCd;
    }

    /**
     * <p>[概 要] 保持情報の文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("keisokuCd = ");
        sb.append(keisokuCd);
        sb.append("knUpFlg = ");
        sb.append(knUpFlg);
        sb.append("knUpKeihouSbtCd = ");
        sb.append(knUpKeihouSbtCd);
        sb.append("knDnFlg = ");
        sb.append(knDnFlg);
        sb.append("knDnKeihouSbtCd = ");
        sb.append(knDnKeihouSbtCd);
        sb.append("hzUpFlg = ");
        sb.append(hzUpFlg);
        sb.append("hzUpFlgKeihouSbtCd = ");
        sb.append(hzUpFlgKeihouSbtCd);
        sb.append("hzDnFlg = ");
        sb.append(hzDnFlg);
        sb.append("hzDnFlgKeihouSbtCd = ");
        sb.append(hzDnFlgKeihouSbtCd);

        return sb.toString();
    }

}

/*
 * $Log: KeisokuGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

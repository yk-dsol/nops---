package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 検索結果のキー値と項目のリストを格納します。</p>
 * <p>[詳 細] 地気端子／計測端子の有無チェックで使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2012/04/02 II-V1-5-3 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/04/02 京谷 和浩 初版
 */
final class ChikiGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChikiGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報内容ＣＤです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別ＣＤです。
     */
    private short keihouSbtCd = NullValueConstants.SHORT_NULL;

    /**
     * 時間しきい値１対象フラグです。
     */
    private int tm1Flg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値１警報種別ＣＤです。
     */
    private short tm1KeihouSbtCd = NullValueConstants.SHORT_NULL;

    /**
     * 時間しきい値２対象フラグです。
     */
    private int tm2Flg = NullValueConstants.INT_NULL;;

    /**
     * 時間しきい値２警報種別ＣＤです。
     */
    private short tm2KeihouSbtCd = NullValueConstants.SHORT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ChikiGetBO() {
        super();
    }

    /**
     * <p>[概 要] 警報内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容ＣＤ
     */
    public void setKeihouCd(int newKeihouCd) {
        this.keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public short getKeihouSbtCd() {
        return keihouSbtCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtCd 警報種別ＣＤ
     */
    public void setKeihouSbtCd(short newKeihouSbtCd) {
        this.keihouSbtCd = newKeihouSbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値１対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１対象フラグ
     */
    public int getTm1Flg() {
        return tm1Flg;
    }

    /**
     * <p>[概 要] 時間しきい値１対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Flg 時間しきい値１対象フラグ
     */
    public void setTm1Flg(int newTm1Flg) {
        this.tm1Flg = newTm1Flg;
    }

    /**
     * <p>[概 要] 時間しきい値１警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１警報種別ＣＤ
     */
    public short getTm1KeihouSbtCd() {
        return tm1KeihouSbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値１警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1KeihouSbtCd 時間しきい値１警報種別ＣＤ
     */
    public void setTm1KeihouSbtCd(short newTm1KeihouSbtCd) {
        this.tm1KeihouSbtCd = newTm1KeihouSbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値２対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２対象フラグ
     */
    public int getTm2Flg() {
        return tm2Flg;
    }

    /**
     * <p>[概 要] 時間しきい値２対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Flg 時間しきい値２対象フラグ
     */
    public void setTm2Flg(int newTm2Flg) {
        this.tm2Flg = newTm2Flg;
    }

    /**
     * <p>[概 要] 時間しきい値２警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２警報種別ＣＤ
     */
    public short getTm2KeihouSbtCd() {
        return tm2KeihouSbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値２警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2KeihouSbtCd 時間しきい値２警報種別ＣＤ
     */
    public void setTm2KeihouSbtCd(short newTm2KeihouSbtCd) {
        this.tm2KeihouSbtCd = newTm2KeihouSbtCd;
    }

    /**
     * <p>[概 要] 保持情報の文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("keihouCd = ");
        sb.append(keihouCd);
        sb.append("keihouSbtCd = ");
        sb.append(keihouSbtCd);
        sb.append("tm1Flg = ");
        sb.append(tm1Flg);
        sb.append("tm1KeihouSbtCd = ");
        sb.append(tm1KeihouSbtCd);
        sb.append("tm2Flg = ");
        sb.append(tm2Flg);
        sb.append("tm2KeihouSbtCd = ");
        sb.append(tm2KeihouSbtCd);

        return sb.toString();
    }

}

/*
 * $Log: ChikiGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

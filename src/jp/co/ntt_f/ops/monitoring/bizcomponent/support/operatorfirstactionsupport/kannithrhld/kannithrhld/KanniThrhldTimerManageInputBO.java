package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡簡易しきい値管理入力情報ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/22 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/22 米谷 幸城 初版
 */
final class KanniThrhldTimerManageInputBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldTimerManageInputBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 管理しきい値管理ＩＤです。
     */
    private long kanniShikiiId = NullValueConstants.LONG_NULL;

    /**
     * 簡易しきい値ステータスコードです。
     */
    private int kanninStsCd = NullValueConstants.INT_NULL;

    /**
     * 上限逸脱開始日時です。
     */
    private Timestamp kanninUpTime = null;

    /**
     * 下限逸脱開始日時です。
     */
    private Timestamp kanninDownTime = null;

    /**
     * 逸脱フラグです。
     */
    private String itsudatsuFlg = null;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * 計測値です。
     */
    private BigDecimal keisoku = null;

    /**
     * <p>[概 要] 管理しきい値管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 管理しきい値管理ＩＤ
     */
    public long getKanniShikiiId() {
        return kanniShikiiId;
    }

    /**
     * <p>[概 要] 管理しきい値管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiId 管理しきい値管理ＩＤ
     */
    public void setKanniShikiiId(long newKanniShikiiId) {
        this.kanniShikiiId = newKanniShikiiId;
    }

    /**
     * <p>[概 要] 簡易しきい値ステータスコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値ステータスコード
     */
    public int getKanninStsCd() {
        return kanninStsCd;
    }

    /**
     * <p>[概 要] 簡易しきい値ステータスコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninStsCd 簡易しきい値ステータスコード
     */
    public void setKanninStsCd(int newKanninStsCd) {
        this.kanninStsCd = newKanninStsCd;
    }

    /**
     * <p>[概 要] 上限逸脱開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限逸脱開始日時
     */
    public Timestamp getKanninUpTime() {
        return kanninUpTime;
    }

    /**
     * <p>[概 要] 上限逸脱開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninUpTime 上限逸脱開始日時
     */
    public void setKanninUpTime(Timestamp newKanninUpTime) {
        this.kanninUpTime = newKanninUpTime;
    }

    /**
     * <p>[概 要] 下限逸脱開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限逸脱開始日時
     */
    public Timestamp getKanninDownTime() {
        return kanninDownTime;
    }

    /**
     * <p>[概 要] 下限逸脱開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninDownTime 下限逸脱開始日時
     */
    public void setKanninDownTime(Timestamp newKanninDownTime) {
        this.kanninDownTime = newKanninDownTime;
    }

    /**
     * <p>[概 要] 県域支店ＣＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 逸脱フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 逸脱フラグ
     */
    public String getItsudatsuFlg() {
        return itsudatsuFlg;
    }

    /**
     * <p>[概 要] 逸脱フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newItsudatsuFlg 逸脱フラグ
     */
    public void setItsudatsuFlg(String newItsudatsuFlg) {
        this.itsudatsuFlg = newItsudatsuFlg;
    }

    /**
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    public BigDecimal getKeisoku() {
        return keisoku;
    }

    /**
     * <p>[概 要] 計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku 計測値
     */
    public void setKeisoku(BigDecimal newKeisoku) {
        this.keisoku = newKeisoku;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {
        this.scCd = newScCd;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");
        sb.append("],");
        sb.append("kanniShikiiId = [");
        sb.append(kanniShikiiId);
        sb.append("],");
        sb.append("kanninStsCd = [");
        sb.append(kanninStsCd);
        sb.append("],");
        sb.append("kanninUpTime = [");
        sb.append(kanninUpTime);
        sb.append("],");
        sb.append("kanninDownTime = [");
        sb.append(kanninDownTime);
        sb.append("],");
        sb.append("itsudatsuFlg = [");
        sb.append(itsudatsuFlg);
        sb.append("],");
        sb.append("eigyoCd = [");
        sb.append(eigyoCd);
        sb.append("],");
        sb.append("scCd = [");
        sb.append(scCd);
        sb.append("],");
        sb.append("keisoku = [");
        sb.append(keisoku);
        sb.append("]");
        return sb.toString();
    }
}

/*
 * $Log: KanniThrhldTimerManageInputBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 計測値情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/xx/xx 初版
 *            2006/12/19 v2_2-28 変更
 *            2007/04/16 CW22-0260 SIバグ修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/12/19 鄭林琳 v2_2-28 変更
 * @author 2007/04/16 山田 直樹 CW22-0260 SIバグ修正
 */
public final class MeasValInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasValInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 警報計測値履歴IDです。
     */
    private long keisokuRid = NullValueConstants.LONG_NULL;

    /**
     * 計測内容CDです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 計測内容名称です。
     */
    private String keisokuNm;

    /**
     * 最新計測内容名称です。
     */
    private String newestKeisokuNm;

    /**
     * 計測値です。
     */
    private BigDecimal keisoku;

    /**
     * 極性です。
     */
    private String kyokusei;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm;

    /**
     * 最新計測単位名称です。
     */
    private String newestKeisokutaniNm;

    /**
     * しきい値設定値です。
     */
    private BigDecimal sikiValue;

    /**
     * 計測端子種別CDです。
     */
    private int keisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 設定値識別CDです。
     */
    private int setteisbtCd = NullValueConstants.INT_NULL;

    /**
     * 設定値識別名称です。
     */
    private String setteisbtNm;

    /**
     * 最新設定値識別名称です。
     */
    private String newestSetteisbtNm;

    //v2_2-28 追加開始
    /**
     * 設定値状態識別CDです。
     */
    private int setteiStatSbtCd = NullValueConstants.INT_NULL;
    //v2_2-28 追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasValInfo() {
    }

    /**
     * <p>[概 要] 警報計測値履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値履歴ID
     */
    public long getKeisokuRid() {
        return this.keisokuRid;
    }

    /**
     * <p>[概 要] 警報計測値履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuRid 警報計測値履歴ID
     */
    public void setKeisokuRid(long newKeisokuRid) {
        this.keisokuRid = newKeisokuRid;
    }

    /**
     * <p>[概 要] 計測内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容CD
     */
    public int getKeisokuCd() {
        return this.keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容CD
     */
    public void setKeisokuCd(int newKeisokuCd) {
        this.keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容名称
     */
    public String getKeisokuNm() {
        return this.keisokuNm;
    }

    /**
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNm 計測内容名称
     */
    public void setKeisokuNm(String newKeisokuNm) {
        this.keisokuNm = newKeisokuNm;
    }

    /**
     * <p>[概 要] 最新計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新計測内容名称
     */
    public String getNewestKeisokuNm() {
        return this.newestKeisokuNm;
    }

    /**
     * <p>[概 要] 最新計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeisokuNm 最新計測内容名称
     */
    public void setNewestKeisokuNm(String newNewestKeisokuNm) {
        this.newestKeisokuNm = newNewestKeisokuNm;
    }

    /**
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    public BigDecimal getKeisoku() {
        return this.keisoku;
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
     * <p>[概 要] 極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性
     */
    public String getKyokusei() {
        return this.kyokusei;
    }

    /**
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokusei 極性
     */
    public void setKyokusei(String newKyokusei) {
        this.kyokusei = newKyokusei;
    }

    /**
     * <p>[概 要] 計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位名称
     */
    public String getKeisokutaniNm() {
        return this.keisokutaniNm;
    }

    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(String newKeisokutaniNm) {
        this.keisokutaniNm = newKeisokutaniNm;
    }

    /**
     * <p>[概 要] 最新計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新計測単位名称
     */
    public String getNewestKeisokutaniNm() {
        return this.newestKeisokutaniNm;
    }

    /**
     * <p>[概 要] 最新計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeisokutaniNm 最新計測単位名称
     */
    public void setNewestKeisokutaniNm(String newNewestKeisokutaniNm) {
        this.newestKeisokutaniNm = newNewestKeisokutaniNm;
    }

    /**
     * <p>[概 要] しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return しきい値設定値
     */
    public BigDecimal getSikiValue() {
        return this.sikiValue;
    }

    /**
     * <p>[概 要] しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikiValue しきい値設定値
     */
    public void setSikiValue(BigDecimal newSikiValue) {
        this.sikiValue = newSikiValue;
    }

    /**
     * <p>[概 要] 計測端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子種別CD
     */
    public int getKeisokutansisbtCd() {
        return this.keisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansisbtCd 計測端子種別CD
     */
    public void setKeisokutansisbtCd(int newKeisokutansisbtCd) {
        this.keisokutansisbtCd = newKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード
     */
    public int getKeisokuErrCd() {
        return this.keisokuErrCd;
    }

    /**
     * <p>[概 要] 計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd 計測値エラーコード
     */
    public void setKeisokuErrCd(int newKeisokuErrCd) {
        this.keisokuErrCd = newKeisokuErrCd;
    }

    /**
     * <p>[概 要] 設定値識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD
     */
    public int getSetteisbtCd() {
        return this.setteisbtCd;
    }

    /**
     * <p>[概 要] 設定値識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28 削除</p>
     * @param newSetteisbtCd 設定値識別CD
     */
    //public void setSetteisbtCd(int newSetteisbtCd) {
    //    this.setteisbtCd = newSetteisbtCd;
    //}

    /**
     * <p>[概 要] 設定値識別CDと設定値状態識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28 追加</p>
     * @param newSetteisbtCd 設定値識別CD
     */
    public void setSetteisbtCd(int newSetteisbtCd) {

        //データ作成中の場合、警報キャッシュの「設定値識別CD」と「設定値状態識別CD」を設定する
        if (newSetteisbtCd >= 100) {
            //設定値識別CDを設定する
            this.setteisbtCd = newSetteisbtCd % 100;
            //設定値状態識別CDを設定する(1:データ作成中,2:設定値解除)
            this.setteiStatSbtCd = newSetteisbtCd / 100;
        } else {
        //通常の場合、警報キャッシュの「設定値識別CD」と「設定値状態識別CD」を設定する
            //設定値識別CDを設定する
            this.setteisbtCd = newSetteisbtCd == NullValueConstants.INT_NULL ? 0 : newSetteisbtCd;
            //設定値状態識別CDに「0:通常」を設定する
            this.setteiStatSbtCd = 0;
        }
    }

    /**
     * <p>[概 要] 設定値識別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別名称
     */
    public String getSetteisbtNm() {
        return this.setteisbtNm;
    }

    /**
     * <p>[概 要] 設定値識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtNm 設定値識別名称
     */
    public void setSetteisbtNm(String newSetteisbtNm) {
        this.setteisbtNm = newSetteisbtNm;
    }

    /**
     * <p>[概 要] 最新設定値識別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別名称
     */
    public String getNewestSetteisbtNm() {
        return this.newestSetteisbtNm;
    }

    /**
     * <p>[概 要] 最新設定値識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSetteisbtNm 最新設定値識別名称
     */
    public void setNewestSetteisbtNm(String newNewestSetteisbtNm) {
        this.newestSetteisbtNm = newNewestSetteisbtNm;
    }

    /**
     * <p>[概 要] 設定値状態識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28 追加</p>
     * @return 設定値状態識別CD
     */
    public int getSetteiStatSbtCd() {
        return setteiStatSbtCd;
    }
    
    /**
     * <p>[概 要] 設定値状態識別CDを設定します。</p>
     * <p>[詳 細] 設定値状態識別CD単一変更の場合のみ使用します。</p>
     * <p>[備 考] 普段はsetSetteisbtCd()</p>[
     * <p>[履 歴] CW22-0260 SI追加</p>
     * @param newNewestSetteisbtNm 設定値状態識別CD
     */
	public void setSetteiStatSbtCd(int newSetteiStatSbtCd) {
		this.setteiStatSbtCd = newSetteiStatSbtCd;
	}
    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 警報計測値履歴ID
        sb.append("keisokuRid = ");
        sb.append(keisokuRid);
        // 計測内容CD
        sb.append(", keisokuCd = ");
        sb.append(keisokuCd);
        // 計測内容名称
        sb.append(", keisokuNm = ");
        sb.append(keisokuNm);
        // 最新計測内容名称
        sb.append(", newestKeisokuNm = ");
        sb.append(newestKeisokuNm);
        // 計測値
        sb.append(", keisoku = ");
        sb.append(keisoku);
        // 極性
        sb.append(", kyokusei = ");
        sb.append(kyokusei);
        // 計測単位名称
        sb.append(", keisokutaniNm = ");
        sb.append(keisokutaniNm);
        // 最新計測単位名称
        sb.append(", newestKeisokutaniNm = ");
        sb.append(newestKeisokutaniNm);
        // しきい値設定値
        sb.append(", sikiValue = ");
        sb.append(sikiValue);
        // 計測端子種別CD
        sb.append(", keisokutansisbtCd = ");
        sb.append(keisokutansisbtCd);
        // 計測値エラーコード
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        // 設定値識別CD
        sb.append(", setteisbtCd = ");
        sb.append(setteisbtCd);
        // 設定値識別名称
        sb.append(", setteisbtNm = ");
        sb.append(setteisbtNm);
        // 最新設定値識別名称
        sb.append(", newestSetteisbtNm = ");
        sb.append(newestSetteisbtNm);
        //v2_2-28 追加開始
        // 設定値状態識別CD
        sb.append(", setteiStatSbtCd = ");
        sb.append(setteiStatSbtCd);
        //v2_2-28 追加終了
        return sb.toString();
    }
}

/*
 * $Log: MeasValInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
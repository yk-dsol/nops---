package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;

/**
 * <p>[概 要] 警報再評価制御処理要求電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中村 哲也
 */
class AlarmReevaluationCtrlBO extends DataSakuseiBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmReevaluationCtrlBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから受信電文を取得するKEYです。
     */
    public static final String PARAM_KEY = "ALARMREEVALUATIONACCEPT_MESSAGE_KEY";

    /**
     * 条件１です。
     */
    public static final int IN_JYOKEN_1 = 1;

    /**
     * 条件２です。
     */
    public static final int IN_JYOKEN_2 = 2;

    /**
     * 条件３です。
     */
    public static final int IN_JYOKEN_3 = 3;

    /**
     * 条件２の結果件数です。
     */
    private int resJyoken2;

    /**
     * 条件３の結果件数です。
     */
    private int resJyoken3;

    /**
     * 処理CDです。
     */
    private int syoriCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDbo コピーの元になるBO
     */
    public AlarmReevaluationCtrlBO(DataSakuseiBO newDbo) {
        super(newDbo);
    }

    /**
     * <p>[概 要] 処理ＣＤを取得します。</p>
     * <p>[詳 細] 1～3を指定（各検索処理毎のIN句を指定）します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaId
     */
    public int getSyoriCd() {
        return this.syoriCd;
    }

    /**
     * <p>[概 要] 処理ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyoriCd データ作成要求ＩＤ
     */
    public void setSyoriCd(int newSyoriCd) {
        this.syoriCd = newSyoriCd;
    }

    /**
     * <p>[概 要] 条件２の検索結果件数を取得します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません。</p>
     * @return resJyoken2
     */
    public int getResJyoken2() {
        return this.resJyoken2;
    }

    /**
     * <p>[概 要] 条件２の検索結果件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResJyoken2 条件２の検索結果件数
     */
    public void setResJyoken2(int newResJyoken2) {
        this.resJyoken2 = newResJyoken2;
    }

    /**
     * <p>[概 要] 条件３の検索結果件数を取得します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません。</p>
     * @return resJyoken3
     */
    public int getResJyoken3() {
        return this.resJyoken3;
    }

    /**
     * <p>[概 要] 条件３の検索結果件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResJyoken3 条件２の検索結果件数
     */
    public void setResJyoken3(int newResJyoken3) {
        this.resJyoken3 = newResJyoken3;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("syoriCd = ").append(this.syoriCd);
        return sb.toString();
    }

}

/*
 * $Log: AlarmReevaluationCtrlBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

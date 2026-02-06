package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;


/**
 * <p>[概 要] 警報確認詳細画面ポップアップ要否を判定するユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/28 CWK2-0283 PT 対応。 </p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 */
public final class ConfirmAlarmDetailPopupJudge {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailPopupJudge.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 警報確認詳細画面ポップアップ要否判定フラグです。
     */
    private boolean confirmAlarmDetailPopupFlg = false;

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static ConfirmAlarmDetailPopupJudge instance = new ConfirmAlarmDetailPopupJudge();

    /**
     * <p>[概 要] このクラスの唯一のインスタンスを返します。</p>
     * <p>[詳 細] 特に有りません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 唯一のインスタンス
     */
    public static ConfirmAlarmDetailPopupJudge getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ConfirmAlarmDetailPopupJudge() {
    }

    /**
     * <p>[概 要] 警報確認詳細画面ポップアップ要否判定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConfirmAlarmDetailPopupFlg 警報確認詳細画面ポップアップ要否判定フラグ
     */
    public void setConfirmAlarmDetailPopupFlg(boolean newConfirmAlarmDetailPopupFlg) {
        this.confirmAlarmDetailPopupFlg = newConfirmAlarmDetailPopupFlg;
    }

    /**
     * <p>[概 要] 警報確認詳細画面ポップアップ要否判定フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認詳細画面ポップアップ要否判定フラグ
     */
    public boolean isConfirmAlarmDetailPopupFlg() {
        return this.confirmAlarmDetailPopupFlg;
    }
}

/*
 * $Log: ConfirmAlarmDetailPopupJudge.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

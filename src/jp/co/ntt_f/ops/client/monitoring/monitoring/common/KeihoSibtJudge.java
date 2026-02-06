package jp.co.ntt_f.ops.client.monitoring.monitoring.common;


import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;

/**
 * <p>[概 要] 警報種別CDを判定します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class KeihoSibtJudge {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoSibtJudge.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private KeihoSibtJudge() {
    }

    /**
     * <p>[概 要] SMJの判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報種別CD
     * @return true:SMJ false:SMJ以外
     */
    public static boolean isSMJ(int keihoSibtCd) {
        return KeihouSbtCdConstants.SMJ == keihoSibtCd;
    }

    /**
     * <p>[概 要] MJの判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報種別CD
     * @return true:MJ false:MJ以外
     */
    public static boolean isMJ(int keihoSibtCd) {
        return KeihouSbtCdConstants.MJ == keihoSibtCd;
    }

    /**
     * <p>[概 要] 通信異常の判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報種別CD
     * @return true:通信異常 false:通信異常以外
     */
    public static boolean isCommTrouble(int keihoSibtCd) {
        return KeihouSbtCdConstants.COMM_TROUBLE == keihoSibtCd;
    }

    /**
     * <p>[概 要] 停電の判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報種別CD
     * @return true:停電 false:停電以外
     */
    public static boolean isPowerFailure(int keihoSibtCd) {
        return KeihouSbtCdConstants.POWER_FAILURE == keihoSibtCd;
    }

    /**
     * <p>[概 要] MNの判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報種別CD
     * @return true:MN false:MN以外
     */
    public static boolean isMN(int keihoSibtCd) {
        return KeihouSbtCdConstants.MN == keihoSibtCd;
    }

    /**
     * <p>[概 要] STの判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報種別CD
     * @return true:ST false:ST以外
     */
    public static boolean isST(int keihoSibtCd) {
        return KeihouSbtCdConstants.ST == keihoSibtCd;
    }

    /**
     * <p>[概 要] DTの判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報種別CD
     * @return true:DT false:DT以外
     */
    public static boolean isDT(int keihoSibtCd) {
        return KeihouSbtCdConstants.DT == keihoSibtCd;
    }

    /**
     * <p>[概 要] DIの判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報種別CD
     * @return true:DI false:DI以外
     */
    public static boolean isDI(int keihoSibtCd) {
        return KeihouSbtCdConstants.DI == keihoSibtCd;
    }

    /**
     * <p>[概 要] USの判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報種別CD
     * @return true:US false:US以外
     */
    public static boolean isUS(int keihoSibtCd) {
        return KeihouSbtCdConstants.US == keihoSibtCd;
    }

    /**
     * <p>[概 要] RE試験中の判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報種別CD
     * @return true:RE試験中 false:RE試験中以外
     */
    public static boolean isReTesting(int keihoSibtCd) {
        return KeihouSbtCdConstants.RE_TESTING == keihoSibtCd;
    }

    /**
     * <p>[概 要] その他の判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報種別CD
     * @return true:その他 false:その他以外
     */
    public static boolean isOthers(int keihoSibtCd) {
        return KeihouSbtCdConstants.OTHERS == keihoSibtCd;
    }
}

/*
 * $Log: KeihoSibtJudge.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */


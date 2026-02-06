package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 設定値状態識別ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/18 v2_2-28 新規
 *            2007/04/16 CW22-0260 SIバグ修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/18 服部 俊平 初版
 * @author 2007/04/16 山田 直樹 CW22-0260 SIバグ修正
 */
public final class SetteiJyotaisbtCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetteiJyotaisbtCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通常を表します。
     */
    public static final int NORMAL = 0;

    /**
     * データ作成中を表します。
     */
    public static final int DATA_MAKING = 1;

    /**
     * 設定値解除を表します。
     */
    public static final int CANCEL_SETUP_VAL = 2;
    
    //CW22-0260 SI追加行
    /**
     * 表示不能を表します。
     */
    public static final int DISP_BAD = 3;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SetteiJyotaisbtCdConstants() {

    }
}

/*
 * $Log: SetteiJyotaisbtCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
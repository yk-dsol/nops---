package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 運用中サイトフラグの定数コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスは定数のみを定義します。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/09 III-V1-5-1 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 2017/05/09 李 恵真 初版
 */
public final class OperatingSiteFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OperatingSiteFlgConstants.java,v 1.6 2017/05/11 00:49:18 chin Exp $";

    /**
     * 現用サイト運用中であることを示します。
     */
    public static final int GENYOU_SITE_OPERATING = 0;

    /**
     * 予備サイト運用中であることを示します。
     */
    public static final int YOBI_SITE_OPERATING = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private OperatingSiteFlgConstants() {
    }

}

/*
 * $Log: OperatingSiteFlgConstants.java,v $
 * Revision 1.6  2017/05/11 00:49:18  chin
 * III-V1-5-1 変更 CDレビュー反映（環境の記載を変更）
 *
 */
package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] SOPHIA側の発見別コードに対応する名称の定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public final class SophiaHakenNmConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SophiaHakenNmConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 「申告」を表す名称です。
     */
    public static final String SINKOKU = "申告";

    /**
     * 「作業」を表す名称です。
     */
    public static final String SAGYOU = "発見";

    /**
     * 「警報」を表す名称です。
     */
    public static final String KEIHOU = "警報";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SophiaHakenNmConstants() {
    }

}

/*
 * $Log: SophiaHakenNmConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
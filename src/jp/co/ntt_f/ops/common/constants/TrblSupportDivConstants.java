package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 障害対応区分の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class TrblSupportDivConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblSupportDivConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 障害対応区分が引継であることを示します。
     */
    public static final int TRANSFER = 1;

    /**
     * 障害対応区分が切戻であることを示します。
     */
    public static final int SWITCHBACK = 2;

    /**
     * 障害対応区分が復旧であることを示します。
     */
    public static final int REST = 3;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TrblSupportDivConstants() {
    }

}

/*
 * $Log: TrblSupportDivConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.monitoring.common.constants;

/**
 * <p>[概 要] マスク状態最新化処理の処理区分定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/28 CWK2-0114PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎　真一
 */
public final class MaskStatNewstProcDivConstants {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaskStatNewstProcDivConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * マスク状態最新化(解除・中断)処理区分です。
     */
    public static final int MASK_CANCEL_STOP = 1;

    /**
     * マスク状態最新化(再開)処理区分です。
     */
    public static final int MASK_RESTART = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MaskStatNewstProcDivConstants() {
    }
}

/*
 * $Log: MaskStatNewstProcDivConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

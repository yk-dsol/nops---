package jp.co.ntt_f.ops.client.common.transitioncontrol;

/**
 * <p>[概 要] 画面の2重生成を防止するための判定に使用するデータを
 *            取得するインタフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/15 CWK2-0048 PT2対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/15 和泉 龍 初版
 */
public interface ITransitionControlData {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: ITransitionControlData.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 2重生成判定で使用する対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public abstract long getSupportBasicId() throws NotSupportedException;

    /**
     * <p>[概 要] 2重生成判定で使用する警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public abstract long getAlarmId() throws NotSupportedException;

    /**
     * <p>[概 要] 2重生成判定で使用するビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public abstract String getBilId() throws NotSupportedException;

    /**
     * <p>[概 要] 2重生成判定で使用する明細IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 明細ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public abstract long getRowId() throws NotSupportedException;
}

/*
 * $Log: ITransitionControlData.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
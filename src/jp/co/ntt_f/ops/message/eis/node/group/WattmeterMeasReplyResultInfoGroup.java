package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.node.items.Denryku;
import jp.co.ntt_f.ops.message.eis.node.items.SensorChNo;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;

/**
 * <p>[概 要] 電力量計測応答結果電文繰り返し部を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 */
public class WattmeterMeasReplyResultInfoGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterMeasReplyResultInfoGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final WattmeterMeasReplyResultInfoGroup NULL
                                        = new WattmeterMeasReplyResultInfoGroup();

    /**
     * センサーチャネル番号です。
     */
    private SensorChNo sensorChNo = SensorChNo.NULL;

    /**
     * 計測値エラーコードです。
     */
    private KeisokuErrCd keisokuErrCd = KeisokuErrCd.NULL;

    /**
     * 電力計測値です。
     */
    private Denryku denryku = Denryku.NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WattmeterMeasReplyResultInfoGroup() {
    }


    /**
     * <p>[概 要] センサーチャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センサーチャネル番号
     */
    public SensorChNo getSensorChNo() {
        return sensorChNo;
    }

    /**
     * <p>[概 要] センサーチャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSensorChNo センサーチャネル番号
     */
    public void setSensorChNo(SensorChNo newSensorChNo) {
        sensorChNo = newSensorChNo;
    }

    /**
     * <p>[概 要] 計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード
     */
    public KeisokuErrCd getKeisokuErrCd() {

        return keisokuErrCd;
    }


    /**
     * <p>[概 要] 計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd 計測値エラーコード
     */
    public void setKeisokuErrCd(KeisokuErrCd newKeisokuErrCd) {

        keisokuErrCd = newKeisokuErrCd;
    }


    /**
     * <p>[概 要] 電力計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力計測値
     */
    public Denryku getDenryku() {
        return denryku;
    }

    /**
     * <p>[概 要] 電力計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDenryku 電力計測値
     */
    public void setDenryku(Denryku newDenryku) {
        denryku = newDenryku;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new WattmeterMeasReplyResultInfoGroup();
    }

    /**
     * <p>[概 要] この電文項目オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文項目オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {

        return new IEisMessageItem[] {
            sensorChNo,
            keisokuErrCd,
            denryku

        };
    }


    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {
        int index = 0;
        sensorChNo = (SensorChNo) items[index++];
        keisokuErrCd = (KeisokuErrCd) items[index++];
        denryku = (Denryku) items[index++];
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        sb.append("sensorChNo = ");
        sb.append(sensorChNo);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", denryku = ");
        sb.append(denryku);
        sb.append("}");

        return new String(sb);

    }

}

/*
 * $Log: WattmeterMeasReplyResultInfoGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

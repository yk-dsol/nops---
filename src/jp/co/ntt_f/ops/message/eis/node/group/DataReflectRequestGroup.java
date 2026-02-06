package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.node.items.DataSaId;
import jp.co.ntt_f.ops.message.eis.node.items.DataSakuseiId;
import jp.co.ntt_f.ops.message.eis.node.items.DataSasbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.DataSatblId;
import jp.co.ntt_f.ops.message.eis.node.items.KansiIraiDt;

/**
 * <p>[概 要] データ反映依頼格納電文繰り返し部を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 */
public class DataReflectRequestGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectRequestGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final DataReflectRequestGroup NULL = new DataReflectRequestGroup();

    /**
     * データ作成要求管理IDです。
     */
    private DataSakuseiId dataSakuseiId = DataSakuseiId.NULL;

    /**
     * データ作成要求IDです。
     */
    private DataSaId dataSaId = DataSaId.NULL;

    /**
     * データ作成識別CDです。
     */
    private DataSasbtCd dataSasbtCd = DataSasbtCd.NULL;

    /**
     * データ作成対象IDです。
     */
    private DataSatblId dataSatblId = DataSatblId.NULL;

    /**
     * 監視依頼日時です。
     */
    private KansiIraiDt kansiIraiDt = KansiIraiDt.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataReflectRequestGroup() {

    }

    /**
     * <p>[概 要] データ作成要求管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求管理ID
     */
    public DataSakuseiId getDataSakuseiId() {
        return dataSakuseiId;
    }

    /**
     * <p>[概 要] データ作成要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSakuseiId データ作成要求管理ID
     */
    public void setDataSakuseiId(DataSakuseiId newDataSakuseiId) {
        this.dataSakuseiId = newDataSakuseiId;
    }

    /**
     * <p>[概 要] データ作成要求IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求ID
     */
    public DataSaId getDataSaId() {
        return dataSaId;
    }

    /**
     * <p>[概 要] データ作成要求IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaId データ作成要求ID
     */
    public void setDataSaId(DataSaId newDataSaId) {
        this.dataSaId = newDataSaId;
    }

    /**
     * <p>[概 要] データ作成識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成識別CD
     */
    public DataSasbtCd getDataSasbtCd() {
        return dataSasbtCd;
    }

    /**
     * <p>[概 要] データ作成識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSasbtCd データ作成識別CD
     */
    public void setDataSasbtCd(DataSasbtCd newDataSasbtCd) {
        this.dataSasbtCd = newDataSasbtCd;
    }

    /**
     * <p>[概 要] データ作成対象IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成対象ID
     */
    public DataSatblId getDataSatblId() {
        return dataSatblId;
    }

    /**
     * <p>[概 要] データ作成対象IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSatblId データ作成対象ID
     */
    public void setDataSatblId(DataSatblId newDataSatblId) {
        this.dataSatblId = newDataSatblId;
    }

    /**
     * <p>[概 要] 監視依頼日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼日時
     */
    public KansiIraiDt getKansiIraiDt() {
        return kansiIraiDt;
    }

    /**
     * <p>[概 要] 監視依頼日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiIraiDt 監視依頼日時
     */
    public void setKansiIraiDt(KansiIraiDt newKansiIraiDt) {
        this.kansiIraiDt = newKansiIraiDt;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new DataReflectRequestGroup();
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
                dataSakuseiId,
                dataSaId,
                dataSasbtCd,
                dataSatblId,
                kansiIraiDt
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
        dataSakuseiId = (DataSakuseiId)items[0];
        dataSaId = (DataSaId)items[1];
        dataSasbtCd = (DataSasbtCd)items[2];
        dataSatblId = (DataSatblId)items[3];
        kansiIraiDt = (KansiIraiDt)items[4];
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
        sb.append("dataSakuseiId = ");
        sb.append(dataSakuseiId);
        sb.append(", dataSaReqId = ");
        sb.append(dataSaId);
        sb.append(", dataSasbtCd = ");
        sb.append(dataSasbtCd);
        sb.append(", dataSatblId = ");
        sb.append(dataSatblId);
        sb.append(", kansiIraiDt = ");
        sb.append(kansiIraiDt);
        sb.append("}");

        return new String(sb);

    }

}

/*
 * $Log: DataReflectRequestGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

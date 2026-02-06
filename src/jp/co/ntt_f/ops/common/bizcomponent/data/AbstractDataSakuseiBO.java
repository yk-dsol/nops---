package jp.co.ntt_f.ops.common.bizcomponent.data;

import java.math.BigDecimal;
import java.util.Date;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] データ作成格納親クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 加奈
 */
public abstract class AbstractDataSakuseiBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractDataSakuseiBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * データ作成要求ＩＤです。
     */
    private long dataSaId = NullValueConstants.LONG_NULL;

    /**
     * データ作成要求者ＩＤです。
     */
    private String dataYoukyuId;

    /**
     * データ作成スキーマ名です。
     */
    private String dataSaNm;

    /**
     * データ作成識別ＣＤです。
     */
    private int dataSasbtCd = NullValueConstants.INT_NULL;

    /**
     * データ作成対象ＩＤです。
     */
    private String dataSatblId;

    /**
     * データ作成フラグです。
     */
    private int dataSaFlg = NullValueConstants.INT_NULL;

    /**
     * データ反映処理状態です。
     */
    private int dataSaSts = NullValueConstants.INT_NULL;

    /**
     * 監視依頼ＩＤです。
     */
    private long kansiIraiId = NullValueConstants.LONG_NULL;

    /**
     * 監視依頼日時です。
     */
    private Date kansiIraiDt;

    /**
     * エラー内容です。
     */
    private String errorNaiyo;

    /**
     * サーバー管理ＩＤです。
     */
    private BigDecimal serverManageId;

    /**
     * データ作成要求管理ＩＤです。
     */
    private long dataSakuseiId = NullValueConstants.LONG_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractDataSakuseiBO() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザＩＤ
     * @param newDataSakuseiId データ作成要求管理ＩＤ
     */
    public AbstractDataSakuseiBO(String newUserId, long newDataSakuseiId) {
        setUserId(newUserId);
        this.dataSakuseiId = newDataSakuseiId;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDbo データ作成要求管理テーブル格納クラス
     */
    public AbstractDataSakuseiBO(DataSakuseiBO newDbo) {
        super(newDbo);
        this.dataSaId = newDbo.getDataSaId();
        this.dataYoukyuId = newDbo.getDataYoukyuId();
        this.dataSaNm = newDbo.getDataSaNm();
        this.dataSasbtCd = newDbo.getDataSasbtCd();
        this.dataSaFlg = newDbo.getDataSaFlg();
        this.dataSaSts = newDbo.getDataSaSts();
        this.kansiIraiId = newDbo.getKansiIraiId();
        this.errorNaiyo = newDbo.getErrorNaiyo();
        this.serverManageId = newDbo.getServerManageId();
        this.dataSakuseiId = newDbo.getDataSakuseiId();
        this.dataSatblId = newDbo.getDataSatblId();
        this.kansiIraiDt = newDbo.getKansiIraiDt();
    }

    /**
     * <p>[概 要] データ作成要求ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaId
     */
    public long getDataSaId() {
        return dataSaId;
    }

    /**
     * <p>[概 要] データ作成要求ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaId データ作成要求ＩＤ
     */
    public void setDataSaId(long newDataSaId) {
        this.dataSaId = newDataSaId;
    }

    /**
     * <p>[概 要] データ作成要求者ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataYoukyuId
     */
    public String getDataYoukyuId() {
        return dataYoukyuId;
    }

    /**
     * <p>[概 要] データ作成要求者ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataYoukyuId データ作成要求者ＩＤ
     */
    public void setDataYoukyuId(String newDataYoukyuId) {
        this.dataYoukyuId = newDataYoukyuId;
    }

    /**
     * <p>[概 要] データ作成スキーマ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaNm
     */
    public String getDataSaNm() {
        return dataSaNm;
    }

    /**
     * <p>[概 要] データ作成スキーマ名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaNm データ作成スキーマ名
     */
    public void setDataSaNm(String newDataSaNm) {
        this.dataSaNm = newDataSaNm;
    }

    /**
     * <p>[概 要] データ作成識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSasbtCd
     */
    public int getDataSasbtCd() {
        return dataSasbtCd;
    }

    /**
     * <p>[概 要] データ作成識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSasbtCd データ作成識別ＣＤ
     */
    public void setDataSasbtCd(int newDataSasbtCd) {
        this.dataSasbtCd = newDataSasbtCd;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSatblId
     */
    public String getDataSatblId() {
        return dataSatblId;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSatblId データ作成対象ＩＤ
     */
    public void setDataSatblId(String newDataSatblId) {
        this.dataSatblId = newDataSatblId;
    }

    /**
     * <p>[概 要] データ作成フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaFlg
     */
    public int getDataSaFlg() {
        return dataSaFlg;
    }

    /**
     * <p>[概 要] データ作成フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaFlg データ作成フラグ
     */
    public void setDataSaFlg(int newDataSaFlg) {
        this.dataSaFlg = newDataSaFlg;
    }

    /**
     * <p>[概 要] データ反映処理状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaFlg
     */
    public int getDataSaSts() {
        return dataSaSts;
    }

    /**
     * <p>[概 要] データ反映処理状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaSts データ反映処理状態
     */
    public void setDataSaSts(int newDataSaSts) {
        this.dataSaSts = newDataSaSts;
    }

    /**
     * <p>[概 要] 監視依頼ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼ＩＤ
     */
    public long getKansiIraiId() {
        return kansiIraiId;
    }

    /**
     * <p>[概 要] 監視依頼ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiIraiId 監視依頼ＩＤ
     */
    public void setKansiIraiId(long newKansiIraiId) {
        this.kansiIraiId = newKansiIraiId;
    }

    /**
     * <p>[概 要] 監視依頼日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼日時
     */
    public Date getKansiIraiDt() {
        return kansiIraiDt;
    }

    /**
     * <p>[概 要] 監視依頼日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiIraiDt 監視依頼日時
     */
    public void setKansiIraiDt(Date newKansiIraiDt) {
        this.kansiIraiDt = newKansiIraiDt;
    }

    /**
     * <p>[概 要] エラー内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容
     */
    public String getErrorNaiyo() {
        return errorNaiyo;
    }

    /**
     * <p>[概 要] エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorNaiyo エラー内容
     */
    public void setErrorNaiyo(String newErrorNaiyo) {
        if (newErrorNaiyo == null) {
            this.errorNaiyo = "";
        } else {
            if (newErrorNaiyo.length() > 200) {
                this.errorNaiyo = newErrorNaiyo.substring(0, 200);
            } else {
                this.errorNaiyo = newErrorNaiyo;
            }
        }
    }

    /**
     * <p>[概 要] サーバー管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバー管理ＩＤ
     */
    public BigDecimal getServerManageId() {
        return serverManageId;
    }

    /**
     * <p>[概 要] サーバー管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerManageId エラー内容
     */
    public void setServerManageId(BigDecimal newServerManageId) {
        this.serverManageId = newServerManageId;
    }

    /**
     * <p>[概 要] データ作成要求管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSakuseiId データ作成要求管理ＩＤ
     */
    public long getDataSakuseiId() {
        return dataSakuseiId;
    }

    /**
     * <p>[概 要] データ作成要求管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSakuseiId データ作成要求管理ＩＤ
     */
    public void setDataSakuseiId(long newDataSakuseiId) {
        this.dataSakuseiId = newDataSakuseiId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", dataSaId = ").append(dataSaId);
        sb.append(", dataYoukyuId = ").append(dataYoukyuId);
        sb.append(", dataSaNm = ").append(dataSaNm);
        sb.append(", dataSasbtCd = ").append(dataSasbtCd);
        sb.append(", dataSatblId = ").append(dataSatblId);
        sb.append(", dataSaFlg = ").append(dataSaFlg);
        sb.append(", dataSaSts = ").append(dataSaSts);
        sb.append(", kansiIraiId = ").append(kansiIraiId);
        sb.append(", kansiIraiDt = ").append(kansiIraiDt);
        sb.append(", errorNiayo = ").append(errorNaiyo);
        sb.append(", serverManageId = ").append(serverManageId);
        sb.append(", dataSakuseiId = ").append(dataSakuseiId);
        return sb.toString();
    }

}

/*
 * $Log: AbstractDataSakuseiBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

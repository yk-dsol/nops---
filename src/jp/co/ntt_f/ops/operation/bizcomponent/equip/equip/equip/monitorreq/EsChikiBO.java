package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import java.util.Date;

/**
 * <p>[概 要] 地気のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class EsChikiBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsChikiBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 地気IDです。
     */
    private String chikiId;

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 地気端子番号です。
     */
    private int chikiTermNo = NullValueConstants.INT_NULL;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 地気端子種別CDです。
     */
    private int tikitansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 停電マスクフラグです。
     */
    private int tidenmskFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスクフラグです。
     */
    private int keihoMskFlg = NullValueConstants.INT_NULL;

    /**
     * 自動配信対象フラグです。
     */
    private int autoDelivFlg = NullValueConstants.INT_NULL;

    /**
     * 自動対応管理フラグです。
     */
    private int autoTaioFlg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値1対象フラグです。
     */
    private int tm1Flg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値1設定値です。
     */
    private int tm1Value = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値1警報種別CDです。
     */
    private int tm1KhsbtCd = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値1対応分類CDです。
     */
    private int tm1ThbriCd = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値1停電マスクフラグです。
     */
    private int tm1TmaskFlg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値1作業警報マスクフラグです。
     */
    private int tm1MaskFlg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値1自動配信対象フラグです。
     */
    private int tm1DelivFlg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値1自動対応管理フラグです。
     */
    private int tm1TaioFlg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値1マクロ警報対象フラグです。
     */
    private int tm1MacroFlg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値2対象フラグです。
     */
    private int tm2Flg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値2設定値です。
     */
    private int tm2Value = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値2警報種別CDです。
     */
    private int tm2KhsbtCd = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値2対応分類CDです。
     */
    private int tm2ThbriCd = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値2停電マスクフラグです。
     */
    private int tm2TmaskFlg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値2作業警報マスクフラグです。
     */
    private int tm2MaskFlg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値2自動配信対象フラグです。
     */
    private int tm2DelivFlg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値2自動対応管理フラグです。
     */
    private int tm2TaioFlg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値2マクロ警報対象フラグです。
     */
    private int tm2MacroFlg = NullValueConstants.INT_NULL;

    /**
     * マクロ警報対象フラグです。
     */
    private int macroFlg = NullValueConstants.INT_NULL;

    /**
     * OIDです。
     */
    private String oid;

    /**
     * MIB種別です。
     */
    private int mibType = NullValueConstants.INT_NULL;

    /**
     * 発生IDです。
     */
    private String hasseiId;

    /**
     * 発生/復旧区分です。
     */
    private int haFuKbn = NullValueConstants.INT_NULL;

    /**
     * データ作成日時です。
     */
    private Date dataTimestanp;

    /**
     * レコード更新日時です。
     */
    private Date recTimestamp;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成BO
     */
    public EsChikiBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] 地気IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気ID
     */
    public String getChikiId() {
        return chikiId;
    }

    /**
     * <p>[概 要] 地気IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiId 地気ID
     */
    public void setChikiId(String newChikiId) {
        chikiId = newChikiId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 地気端子番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子番号
     */
    public int getChikiTermNo() {
        return chikiTermNo;
    }

    /**
     * <p>[概 要] 地気端子番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiTermNo 地気端子番号
     */
    public void setChikiTermNo(int newChikiTermNo) {
        chikiTermNo = newChikiTermNo;
    }

    /**
     * <p>[概 要] 警報内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別CD
     */
    public int getTikitansisbtCd() {
        return tikitansisbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtCd 地気端子種別CD
     */
    public void setTikitansisbtCd(int newTikitansisbtCd) {
        tikitansisbtCd = newTikitansisbtCd;
    }

    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public int getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {
        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクフラグ
     */
    public int getTidenmskFlg() {
        return tidenmskFlg;
    }

    /**
     * <p>[概 要] 停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskFlg 停電マスクフラグ
     */
    public void setTidenmskFlg(int newTidenmskFlg) {
        tidenmskFlg = newTidenmskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクフラグ
     */
    public int getKeihoMskFlg() {
        return keihoMskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskFlg 警報マスクフラグ
     */
    public void setKeihoMskFlg(int newKeihoMskFlg) {
        keihoMskFlg = newKeihoMskFlg;
    }

    /**
     * <p>[概 要] 自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動配信対象フラグ
     */
    public int getAutoDelivFlg() {
        return autoDelivFlg;
    }

    /**
     * <p>[概 要] 自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoDelivFlg 自動配信対象フラグ
     */
    public void setAutoDelivFlg(int newAutoDelivFlg) {
        autoDelivFlg = newAutoDelivFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動対応管理フラグ
     */
    public int getAutoTaioFlg() {
        return autoTaioFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoTaioFlg 自動対応管理フラグ
     */
    public void setAutoTaioFlg(int newAutoTaioFlg) {
        autoTaioFlg = newAutoTaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1対象フラグ
     */
    public int getTm1Flg() {
        return tm1Flg;
    }

    /**
     * <p>[概 要] 時間しきい値1対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Flg 時間しきい値1対象フラグ
     */
    public void setTm1Flg(int newTm1Flg) {
        tm1Flg = newTm1Flg;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1設定値
     */
    public int getTm1Value() {
        return tm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Value 時間しきい値1設定値
     */
    public void setTm1Value(int newTm1Value) {
        tm1Value = newTm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値1警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1警報種別CD
     */
    public int getTm1KhsbtCd() {
        return tm1KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値1警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1KhsbtCd 時間しきい値1警報種別CD
     */
    public void setTm1KhsbtCd(int newTm1KhsbtCd) {
        tm1KhsbtCd = newTm1KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値1対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1対応分類CD
     */
    public int getTm1ThbriCd() {
        return tm1ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値1対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1ThbriCd 時間しきい値1対応分類CD
     */
    public void setTm1ThbriCd(int newTm1ThbriCd) {
        tm1ThbriCd = newTm1ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値1停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1停電マスクフラグ
     */
    public int getTm1TmaskFlg() {
        return tm1TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1TmaskFlg 時間しきい値1停電マスクフラグ
     */
    public void setTm1TmaskFlg(int newTm1TmaskFlg) {
        tm1TmaskFlg = newTm1TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1作業警報マスクフラグ
     */
    public int getTm1MaskFlg() {
        return tm1MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1MaskFlg 時間しきい値1作業警報マスクフラグ
     */
    public void setTm1MaskFlg(int newTm1MaskFlg) {
        tm1MaskFlg = newTm1MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1自動配信対象フラグ
     */
    public int getTm1DelivFlg() {
        return tm1DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1DelivFlg 時間しきい値1自動配信対象フラグ
     */
    public void setTm1DelivFlg(int newTm1DelivFlg) {
        tm1DelivFlg = newTm1DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1自動対応管理フラグ
     */
    public int getTm1TaioFlg() {
        return tm1TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1TaioFlg 時間しきい値1自動対応管理フラグ
     */
    public void setTm1TaioFlg(int newTm1TaioFlg) {
        tm1TaioFlg = newTm1TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1マクロ警報対象フラグ
     */
    public int getTm1MacroFlg() {
        return tm1MacroFlg;
    }

    /**
     * <p>[概 要] 時間しきい値1マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1MacroFlg 時間しきい値1マクロ警報対象フラグ
     */
    public void setTm1MacroFlg(int newTm1MacroFlg) {
        tm1MacroFlg = newTm1MacroFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2対象フラグ
     */
    public int getTm2Flg() {
        return tm2Flg;
    }

    /**
     * <p>[概 要] 時間しきい値2対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Flg 時間しきい値2対象フラグ
     */
    public void setTm2Flg(int newTm2Flg) {
        tm2Flg = newTm2Flg;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2設定値
     */
    public int getTm2Value() {
        return tm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Value 時間しきい値2設定値
     */
    public void setTm2Value(int newTm2Value) {
        tm2Value = newTm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値2警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2警報種別CD
     */
    public int getTm2KhsbtCd() {
        return tm2KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値2警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2KhsbtCd 時間しきい値2警報種別CD
     */
    public void setTm2KhsbtCd(int newTm2KhsbtCd) {
        tm2KhsbtCd = newTm2KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値2対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2対応分類CD
     */
    public int getTm2ThbriCd() {
        return tm2ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値2対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2ThbriCd 時間しきい値2対応分類CD
     */
    public void setTm2ThbriCd(int newTm2ThbriCd) {
        tm2ThbriCd = newTm2ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値2停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2停電マスクフラグ
     */
    public int getTm2TmaskFlg() {
        return tm2TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2TmaskFlg 時間しきい値2停電マスクフラグ
     */
    public void setTm2TmaskFlg(int newTm2TmaskFlg) {
        tm2TmaskFlg = newTm2TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2作業警報マスクフラグ
     */
    public int getTm2MaskFlg() {
        return tm2MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2MaskFlg 時間しきい値2作業警報マスクフラグ
     */
    public void setTm2MaskFlg(int newTm2MaskFlg) {
        tm2MaskFlg = newTm2MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2自動配信対象フラグ
     */
    public int getTm2DelivFlg() {
        return tm2DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2DelivFlg 時間しきい値2自動配信対象フラグ
     */
    public void setTm2DelivFlg(int newTm2DelivFlg) {
        tm2DelivFlg = newTm2DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2自動対応管理フラグ
     */
    public int getTm2TaioFlg() {
        return tm2TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2TaioFlg 時間しきい値2自動対応管理フラグ
     */
    public void setTm2TaioFlg(int newTm2TaioFlg) {
        tm2TaioFlg = newTm2TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2マクロ警報対象フラグ
     */
    public int getTm2MacroFlg() {
        return tm2MacroFlg;
    }

    /**
     * <p>[概 要] 時間しきい値2マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2MacroFlg 時間しきい値2マクロ警報対象フラグ
     */
    public void setTm2MacroFlg(int newTm2MacroFlg) {
        tm2MacroFlg = newTm2MacroFlg;
    }

    /**
     * <p>[概 要] マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報対象フラグ
     */
    public int getMacroFlg() {
        return macroFlg;
    }

    /**
     * <p>[概 要] マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroFlg マクロ警報対象フラグ
     */
    public void setMacroFlg(int newMacroFlg) {
        macroFlg = newMacroFlg;
    }

    /**
     * <p>[概 要] OIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OID
     */
    public String getOid() {
        return oid;
    }

    /**
     * <p>[概 要] OIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOid OID
     */
    public void setOid(String newOid) {
        oid = newOid;
    }

    /**
     * <p>[概 要] MIB種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MIB種別
     */
    public int getMibType() {
        return mibType;
    }

    /**
     * <p>[概 要] MIB種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMibType MIB種別
     */
    public void setMibType(int newMibType) {
        mibType = newMibType;
    }

    /**
     * <p>[概 要] 発生IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生ID
     */
    public String getHasseiId() {
        return hasseiId;
    }

    /**
     * <p>[概 要] 発生IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHasseiId 発生ID
     */
    public void setHasseiId(String newHasseiId) {
        hasseiId = newHasseiId;
    }

    /**
     * <p>[概 要] 発生/復旧区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生/復旧区分
     */
    public int getHaFuKbn() {
        return haFuKbn;
    }

    /**
     * <p>[概 要] 発生/復旧区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHaFuKbn 発生/復旧区分
     */
    public void setHaFuKbn(int newHaFuKbn) {
        haFuKbn = newHaFuKbn;
    }

    /**
     * <p>[概 要] データ作成日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成日時
     */
    public Date getDataTimestanp() {
        return dataTimestanp;
    }

    /**
     * <p>[概 要] データ作成日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataTimestanp データ作成日時
     */
    public void setDataTimestanp(Date newDataTimestanp) {
        dataTimestanp = newDataTimestanp;
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Date getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Date newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("chikiId = ");
        sb.append(chikiId);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", chikiTermNo = ");
        sb.append(chikiTermNo);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", tikitansisbtCd = ");
        sb.append(tikitansisbtCd);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", tidenmskFlg = ");
        sb.append(tidenmskFlg);
        sb.append(", keihoMskFlg = ");
        sb.append(keihoMskFlg);
        sb.append(", autoDelivFlg = ");
        sb.append(autoDelivFlg);
        sb.append(", autoTaioFlg = ");
        sb.append(autoTaioFlg);
        sb.append(", tm1Flg = ");
        sb.append(tm1Flg);
        sb.append(", tm1Value = ");
        sb.append(tm1Value);
        sb.append(", tm1KhsbtCd = ");
        sb.append(tm1KhsbtCd);
        sb.append(", tm1ThbriCd = ");
        sb.append(tm1ThbriCd);
        sb.append(", tm1TmaskFlg = ");
        sb.append(tm1TmaskFlg);
        sb.append(", tm1MaskFlg = ");
        sb.append(tm1MaskFlg);
        sb.append(", tm1DelivFlg = ");
        sb.append(tm1DelivFlg);
        sb.append(", tm1TaioFlg = ");
        sb.append(tm1TaioFlg);
        sb.append(", tm1MacroFlg = ");
        sb.append(tm1MacroFlg);
        sb.append(", tm2Flg = ");
        sb.append(tm2Flg);
        sb.append(", tm2Value = ");
        sb.append(tm2Value);
        sb.append(", tm2KhsbtCd = ");
        sb.append(tm2KhsbtCd);
        sb.append(", tm2ThbriCd = ");
        sb.append(tm2ThbriCd);
        sb.append(", tm2TmaskFlg = ");
        sb.append(tm2TmaskFlg);
        sb.append(", tm2MaskFlg = ");
        sb.append(tm2MaskFlg);
        sb.append(", tm2DelivFlg = ");
        sb.append(tm2DelivFlg);
        sb.append(", tm2TaioFlg = ");
        sb.append(tm2TaioFlg);
        sb.append(", tm2MacroFlg = ");
        sb.append(tm2MacroFlg);
        sb.append(", macroFlg = ");
        sb.append(macroFlg);
        sb.append(", oid = ");
        sb.append(oid);
        sb.append(", mibType = ");
        sb.append(mibType);
        sb.append(", hasseiId = ");
        sb.append(hasseiId);
        sb.append(", haFuKbn = ");
        sb.append(haFuKbn);
        sb.append(", dataTimestanp = ");
        sb.append(dataTimestanp);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();

    }

}

/*
 * $Log: EsChikiBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

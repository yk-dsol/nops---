package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>[概 要] 計測のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class EsKeisokuBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKeisokuBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 計測IDです。
     */
    private String keisokuId;

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 計測端子番号です。
     */
    private int keisokuNo = NullValueConstants.INT_NULL;

    /**
     * 計測内容CDです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 計測端子種別CDです。
     */
    private int keisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 計測単位CDです。
     */
    private int keisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 倍率です。
     */
    private BigDecimal bairitu;

    /**
     * 補正値です。
     */
    private BigDecimal hosei;

    /**
     * 定格容量値です。
     */
    private BigDecimal teikaku;

    /**
     * 監視上限しきい値対象フラグです。
     */
    private int knUpFlg = NullValueConstants.INT_NULL;

    /**
     * 監視上限しきい値設定値です。
     */
    private BigDecimal knUpValue;

    /**
     * 監視上限しきい値警報種別CDです。
     */
    private int knUpKhsbtCd = NullValueConstants.INT_NULL;

    /**
     * 監視上限しきい値対応分類CDです。
     */
    private int knUpThbriCd = NullValueConstants.INT_NULL;

    /**
     * 監視上限しきい値停電マスクフラグです。
     */
    private int knUpTmaskFlg = NullValueConstants.INT_NULL;

    /**
     * 監視上限しきい値作業警報マスクフラグです。
     */
    private int knUpMaskFlg = NullValueConstants.INT_NULL;

    /**
     * 監視上限しきい値自動配信対象フラグです。
     */
    private int knUpDelivFlg = NullValueConstants.INT_NULL;

    /**
     * 監視上限しきい値自動対応管理フラグです。
     */
    private int knUpTaioFlg = NullValueConstants.INT_NULL;

    /**
     * 監視上限しきい値マクロ警報対象フラグです。
     */
    private int knUpMacroFlg = NullValueConstants.INT_NULL;

    /**
     * 監視下限しきい値対象フラグです。
     */
    private int knDnFlg = NullValueConstants.INT_NULL;

    /**
     * 監視下限しきい値設定値です。
     */
    private BigDecimal knDnValue;

    /**
     * 監視下限しきい値警報種別CDです。
     */
    private int knDnKhsbtCd = NullValueConstants.INT_NULL;

    /**
     * 監視下限しきい値対応分類CDです。
     */
    private int knDnThbriCd = NullValueConstants.INT_NULL;

    /**
     * 監視下限しきい値停電マスクフラグです。
     */
    private int knDnTmaskFlg = NullValueConstants.INT_NULL;

    /**
     * 監視下限しきい値作業警報マスクフラグです。
     */
    private int knDnMaskFlg = NullValueConstants.INT_NULL;

    /**
     * 監視下限しきい値自動配信対象フラグです。
     */
    private int knDnDelivFlg = NullValueConstants.INT_NULL;

    /**
     * 監視下限しきい値自動対応管理フラグです。
     */
    private int knDnTaioFlg = NullValueConstants.INT_NULL;

    /**
     * 監視下限しきい値マクロ警報対象フラグです。
     */
    private int knDnMacroFlg = NullValueConstants.INT_NULL;

    /**
     * 保全上限しきい値対象フラグです。
     */
    private int hzUpFlg = NullValueConstants.INT_NULL;

    /**
     * 保全上限しきい値設定値です。
     */
    private BigDecimal hzUpValue;

    /**
     * 保全上限しきい値警報種別CDです。
     */
    private int hzUpKhsbtCd = NullValueConstants.INT_NULL;

    /**
     * 保全上限しきい値対応分類CDです。
     */
    private int hzUpThbriCd = NullValueConstants.INT_NULL;

    /**
     * 保全上限しきい値停電マスクフラグです。
     */
    private int hzUpTmaskFlg = NullValueConstants.INT_NULL;

    /**
     * 保全上限しきい値作業警報マスクフラグです。
     */
    private int hzUpMaskFlg = NullValueConstants.INT_NULL;

    /**
     * 保全上限しきい値自動配信対象フラグです。
     */
    private int hzUpDelivFlg = NullValueConstants.INT_NULL;

    /**
     * 保全上限しきい値自動対応管理フラグです。
     */
    private int hzUpTaioFlg = NullValueConstants.INT_NULL;

    /**
     * 保全上限しきい値マクロ警報対象フラグです。
     */
    private int hzUpMacroFlg = NullValueConstants.INT_NULL;

    /**
     * 保全下限しきい値対象フラグです。
     */
    private int hzDnFlg = NullValueConstants.INT_NULL;

    /**
     * 保全下限しきい値設定値です。
     */
    private BigDecimal hzDnValue;

    /**
     * 保全下限しきい値警報種別CDです。
     */
    private int hzDnKhsbtCd = NullValueConstants.INT_NULL;

    /**
     * 保全下限しきい値対応分類CDです。
     */
    private int hzDnThbriCd = NullValueConstants.INT_NULL;

    /**
     * 保全下限しきい値停電マスクフラグです。
     */
    private int hzDnTmaskFlg = NullValueConstants.INT_NULL;

    /**
     * 保全下限しきい値作業警報マスクフラグです。
     */
    private int hzDnMaskFlg = NullValueConstants.INT_NULL;

    /**
     * 保全下限しきい値自動配信対象フラグです。
     */
    private int hzDnDelivFlg = NullValueConstants.INT_NULL;

    /**
     * 保全下限しきい値自動対応管理フラグです。
     */
    private int hzDnTaioFlg = NullValueConstants.INT_NULL;

    /**
     * 保全下限しきい値マクロ警報対象フラグです。
     */
    private int hzDnMacroFlg = NullValueConstants.INT_NULL;

    /**
     * OIDです。
     */
    private String oid;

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
    public EsKeisokuBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] 計測IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測ID
     */
    public String getKeisokuId() {
        return keisokuId;
    }

    /**
     * <p>[概 要] 計測IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuId 計測ID
     */
    public void setKeisokuId(String newKeisokuId) {
        keisokuId = newKeisokuId;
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
     * <p>[概 要] 計測端子番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子番号
     */
    public int getKeisokuNo() {
        return keisokuNo;
    }

    /**
     * <p>[概 要] 計測端子番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNo 計測端子番号
     */
    public void setKeisokuNo(int newKeisokuNo) {
        keisokuNo = newKeisokuNo;
    }

    /**
     * <p>[概 要] 計測内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容CD
     */
    public int getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容CD
     */
    public void setKeisokuCd(int newKeisokuCd) {
        keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 計測端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子種別CD
     */
    public int getKeisokutansisbtCd() {
        return keisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansisbtCd 計測端子種別CD
     */
    public void setKeisokutansisbtCd(int newKeisokutansisbtCd) {
        keisokutansisbtCd = newKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測単位CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位CD
     */
    public int getKeisokutaniCd() {
        return keisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCd 計測単位CD
     */
    public void setKeisokutaniCd(int newKeisokutaniCd) {
        keisokutaniCd = newKeisokutaniCd;
    }

    /**
     * <p>[概 要] 倍率を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 倍率
     */
    public BigDecimal getBairitu() {
        return bairitu;
    }

    /**
     * <p>[概 要] 倍率を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBairitu 倍率
     */
    public void setBairitu(BigDecimal newBairitu) {
        bairitu = newBairitu;
    }

    /**
     * <p>[概 要] 補正値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 補正値
     */
    public BigDecimal getHosei() {
        return hosei;
    }

    /**
     * <p>[概 要] 補正値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHosei 補正値
     */
    public void setHosei(BigDecimal newHosei) {
        hosei = newHosei;
    }

    /**
     * <p>[概 要] 定格容量値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定格容量値
     */
    public BigDecimal getTeikaku() {
        return teikaku;
    }

    /**
     * <p>[概 要] 定格容量値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikaku 定格容量値
     */
    public void setTeikaku(BigDecimal newTeikaku) {
        teikaku = newTeikaku;
    }

    /**
     * <p>[概 要] 監視上限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値対象フラグ
     */
    public int getKnUpFlg() {
        return knUpFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpFlg 監視上限しきい値対象フラグ
     */
    public void setKnUpFlg(int newKnUpFlg) {
        knUpFlg = newKnUpFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値設定値
     */
    public BigDecimal getKnUpValue() {
        return knUpValue;
    }

    /**
     * <p>[概 要] 監視上限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpValue 監視上限しきい値設定値
     */
    public void setKnUpValue(BigDecimal newKnUpValue) {
        knUpValue = newKnUpValue;
    }

    /**
     * <p>[概 要] 監視上限しきい値警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値警報種別CD
     */
    public int getKnUpKhsbtCd() {
        return knUpKhsbtCd;
    }

    /**
     * <p>[概 要] 監視上限しきい値警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpKhsbtCd 監視上限しきい値警報種別CD
     */
    public void setKnUpKhsbtCd(int newKnUpKhsbtCd) {
        knUpKhsbtCd = newKnUpKhsbtCd;
    }

    /**
     * <p>[概 要] 監視上限しきい値対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値対応分類CD
     */
    public int getKnUpThbriCd() {
        return knUpThbriCd;
    }

    /**
     * <p>[概 要] 監視上限しきい値対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpThbriCd 監視上限しきい値対応分類CD
     */
    public void setKnUpThbriCd(int newKnUpThbriCd) {
        knUpThbriCd = newKnUpThbriCd;
    }

    /**
     * <p>[概 要] 監視上限しきい値停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値停電マスクフラグ
     */
    public int getKnUpTmaskFlg() {
        return knUpTmaskFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpTmaskFlg 監視上限しきい値停電マスクフラグ
     */
    public void setKnUpTmaskFlg(int newKnUpTmaskFlg) {
        knUpTmaskFlg = newKnUpTmaskFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値作業警報マスクフラグ
     */
    public int getKnUpMaskFlg() {
        return knUpMaskFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpMaskFlg 監視上限しきい値作業警報マスクフラグ
     */
    public void setKnUpMaskFlg(int newKnUpMaskFlg) {
        knUpMaskFlg = newKnUpMaskFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値自動配信対象フラグ
     */
    public int getKnUpDelivFlg() {
        return knUpDelivFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpDelivFlg 監視上限しきい値自動配信対象フラグ
     */
    public void setKnUpDelivFlg(int newKnUpDelivFlg) {
        knUpDelivFlg = newKnUpDelivFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値自動対応管理フラグ
     */
    public int getKnUpTaioFlg() {
        return knUpTaioFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpTaioFlg 監視上限しきい値自動対応管理フラグ
     */
    public void setKnUpTaioFlg(int newKnUpTaioFlg) {
        knUpTaioFlg = newKnUpTaioFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値マクロ警報対象フラグ
     */
    public int getKnUpMacroFlg() {
        return knUpMacroFlg;
    }

    /**
     * <p>[概 要] 監視上限しきい値マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpMacroFlg 監視上限しきい値マクロ警報対象フラグ
     */
    public void setKnUpMacroFlg(int newKnUpMacroFlg) {
        knUpMacroFlg = newKnUpMacroFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値対象フラグ
     */
    public int getKnDnFlg() {
        return knDnFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnFlg 監視下限しきい値対象フラグ
     */
    public void setKnDnFlg(int newKnDnFlg) {
        knDnFlg = newKnDnFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値設定値
     */
    public BigDecimal getKnDnValue() {
        return knDnValue;
    }

    /**
     * <p>[概 要] 監視下限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnValue 監視下限しきい値設定値
     */
    public void setKnDnValue(BigDecimal newKnDnValue) {
        knDnValue = newKnDnValue;
    }

    /**
     * <p>[概 要] 監視下限しきい値警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値警報種別CD
     */
    public int getKnDnKhsbtCd() {
        return knDnKhsbtCd;
    }

    /**
     * <p>[概 要] 監視下限しきい値警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnKhsbtCd 監視下限しきい値警報種別CD
     */
    public void setKnDnKhsbtCd(int newKnDnKhsbtCd) {
        knDnKhsbtCd = newKnDnKhsbtCd;
    }

    /**
     * <p>[概 要] 監視下限しきい値対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値対応分類CD
     */
    public int getKnDnThbriCd() {
        return knDnThbriCd;
    }

    /**
     * <p>[概 要] 監視下限しきい値対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnThbriCd 監視下限しきい値対応分類CD
     */
    public void setKnDnThbriCd(int newKnDnThbriCd) {
        knDnThbriCd = newKnDnThbriCd;
    }

    /**
     * <p>[概 要] 監視下限しきい値停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値停電マスクフラグ
     */
    public int getKnDnTmaskFlg() {
        return knDnTmaskFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnTmaskFlg 監視下限しきい値停電マスクフラグ
     */
    public void setKnDnTmaskFlg(int newKnDnTmaskFlg) {
        knDnTmaskFlg = newKnDnTmaskFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値作業警報マスクフラグ
     */
    public int getKnDnMaskFlg() {
        return knDnMaskFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnMaskFlg 監視下限しきい値作業警報マスクフラグ
     */
    public void setKnDnMaskFlg(int newKnDnMaskFlg) {
        knDnMaskFlg = newKnDnMaskFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値自動配信対象フラグ
     */
    public int getKnDnDelivFlg() {
        return knDnDelivFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnDelivFlg 監視下限しきい値自動配信対象フラグ
     */
    public void setKnDnDelivFlg(int newKnDnDelivFlg) {
        knDnDelivFlg = newKnDnDelivFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値自動対応管理フラグ
     */
    public int getKnDnTaioFlg() {
        return knDnTaioFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnTaioFlg 監視下限しきい値自動対応管理フラグ
     */
    public void setKnDnTaioFlg(int newKnDnTaioFlg) {
        knDnTaioFlg = newKnDnTaioFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値マクロ警報対象フラグ
     */
    public int getKnDnMacroFlg() {
        return knDnMacroFlg;
    }

    /**
     * <p>[概 要] 監視下限しきい値マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnMacroFlg 監視下限しきい値マクロ警報対象フラグ
     */
    public void setKnDnMacroFlg(int newKnDnMacroFlg) {
        knDnMacroFlg = newKnDnMacroFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値対象フラグ
     */
    public int getHzUpFlg() {
        return hzUpFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpFlg 保全上限しきい値対象フラグ
     */
    public void setHzUpFlg(int newHzUpFlg) {
        hzUpFlg = newHzUpFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値設定値
     */
    public BigDecimal getHzUpValue() {
        return hzUpValue;
    }

    /**
     * <p>[概 要] 保全上限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpValue 保全上限しきい値設定値
     */
    public void setHzUpValue(BigDecimal newHzUpValue) {
        hzUpValue = newHzUpValue;
    }

    /**
     * <p>[概 要] 保全上限しきい値警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値警報種別CD
     */
    public int getHzUpKhsbtCd() {
        return hzUpKhsbtCd;
    }

    /**
     * <p>[概 要] 保全上限しきい値警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpKhsbtCd 保全上限しきい値警報種別CD
     */
    public void setHzUpKhsbtCd(int newHzUpKhsbtCd) {
        hzUpKhsbtCd = newHzUpKhsbtCd;
    }

    /**
     * <p>[概 要] 保全上限しきい値対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値対応分類CD
     */
    public int getHzUpThbriCd() {
        return hzUpThbriCd;
    }

    /**
     * <p>[概 要] 保全上限しきい値対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpThbriCd 保全上限しきい値対応分類CD
     */
    public void setHzUpThbriCd(int newHzUpThbriCd) {
        hzUpThbriCd = newHzUpThbriCd;
    }

    /**
     * <p>[概 要] 保全上限しきい値停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値停電マスクフラグ
     */
    public int getHzUpTmaskFlg() {
        return hzUpTmaskFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpTmaskFlg 保全上限しきい値停電マスクフラグ
     */
    public void setHzUpTmaskFlg(int newHzUpTmaskFlg) {
        hzUpTmaskFlg = newHzUpTmaskFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値作業警報マスクフラグ
     */
    public int getHzUpMaskFlg() {
        return hzUpMaskFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpMaskFlg 保全上限しきい値作業警報マスクフラグ
     */
    public void setHzUpMaskFlg(int newHzUpMaskFlg) {
        hzUpMaskFlg = newHzUpMaskFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値自動配信対象フラグ
     */
    public int getHzUpDelivFlg() {
        return hzUpDelivFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpDelivFlg 保全上限しきい値自動配信対象フラグ
     */
    public void setHzUpDelivFlg(int newHzUpDelivFlg) {
        hzUpDelivFlg = newHzUpDelivFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値自動対応管理フラグ
     */
    public int getHzUpTaioFlg() {
        return hzUpTaioFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpTaioFlg 保全上限しきい値自動対応管理フラグ
     */
    public void setHzUpTaioFlg(int newHzUpTaioFlg) {
        hzUpTaioFlg = newHzUpTaioFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値マクロ警報対象フラグ
     */
    public int getHzUpMacroFlg() {
        return hzUpMacroFlg;
    }

    /**
     * <p>[概 要] 保全上限しきい値マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpMacroFlg 保全上限しきい値マクロ警報対象フラグ
     */
    public void setHzUpMacroFlg(int newHzUpMacroFlg) {
        hzUpMacroFlg = newHzUpMacroFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値対象フラグ
     */
    public int getHzDnFlg() {
        return hzDnFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnFlg 保全下限しきい値対象フラグ
     */
    public void setHzDnFlg(int newHzDnFlg) {
        hzDnFlg = newHzDnFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値設定値
     */
    public BigDecimal getHzDnValue() {
        return hzDnValue;
    }

    /**
     * <p>[概 要] 保全下限しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnValue 保全下限しきい値設定値
     */
    public void setHzDnValue(BigDecimal newHzDnValue) {
        hzDnValue = newHzDnValue;
    }

    /**
     * <p>[概 要] 保全下限しきい値警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値警報種別CD
     */
    public int getHzDnKhsbtCd() {
        return hzDnKhsbtCd;
    }

    /**
     * <p>[概 要] 保全下限しきい値警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnKhsbtCd 保全下限しきい値警報種別CD
     */
    public void setHzDnKhsbtCd(int newHzDnKhsbtCd) {
        hzDnKhsbtCd = newHzDnKhsbtCd;
    }

    /**
     * <p>[概 要] 保全下限しきい値対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値対応分類CD
     */
    public int getHzDnThbriCd() {
        return hzDnThbriCd;
    }

    /**
     * <p>[概 要] 保全下限しきい値対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnThbriCd 保全下限しきい値対応分類CD
     */
    public void setHzDnThbriCd(int newHzDnThbriCd) {
        hzDnThbriCd = newHzDnThbriCd;
    }

    /**
     * <p>[概 要] 保全下限しきい値停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値停電マスクフラグ
     */
    public int getHzDnTmaskFlg() {
        return hzDnTmaskFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnTmaskFlg 保全下限しきい値停電マスクフラグ
     */
    public void setHzDnTmaskFlg(int newHzDnTmaskFlg) {
        hzDnTmaskFlg = newHzDnTmaskFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値作業警報マスクフラグ
     */
    public int getHzDnMaskFlg() {
        return hzDnMaskFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnMaskFlg 保全下限しきい値作業警報マスクフラグ
     */
    public void setHzDnMaskFlg(int newHzDnMaskFlg) {
        hzDnMaskFlg = newHzDnMaskFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値自動配信対象フラグ
     */
    public int getHzDnDelivFlg() {
        return hzDnDelivFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnDelivFlg 保全下限しきい値自動配信対象フラグ
     */
    public void setHzDnDelivFlg(int newHzDnDelivFlg) {
        hzDnDelivFlg = newHzDnDelivFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値自動対応管理フラグ
     */
    public int getHzDnTaioFlg() {
        return hzDnTaioFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnTaioFlg 保全下限しきい値自動対応管理フラグ
     */
    public void setHzDnTaioFlg(int newHzDnTaioFlg) {
        hzDnTaioFlg = newHzDnTaioFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値マクロ警報対象フラグ
     */
    public int getHzDnMacroFlg() {
        return hzDnMacroFlg;
    }

    /**
     * <p>[概 要] 保全下限しきい値マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnMacroFlg 保全下限しきい値マクロ警報対象フラグ
     */
    public void setHzDnMacroFlg(int newHzDnMacroFlg) {
        hzDnMacroFlg = newHzDnMacroFlg;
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
        sb.append("keisokuId = ");
        sb.append(keisokuId);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", keisokuNo = ");
        sb.append(keisokuNo);
        sb.append(", keisokuCd = ");
        sb.append(keisokuCd);
        sb.append(", keisokutansisbtCd = ");
        sb.append(keisokutansisbtCd);
        sb.append(", keisokutaniCd = ");
        sb.append(keisokutaniCd);
        sb.append(", bairitu = ");
        sb.append(bairitu);
        sb.append(", hosei = ");
        sb.append(hosei);
        sb.append(", teikaku = ");
        sb.append(teikaku);
        sb.append(", knUpFlg = ");
        sb.append(knUpFlg);
        sb.append(", knUpValue = ");
        sb.append(knUpValue);
        sb.append(", knUpKhsbtCd = ");
        sb.append(knUpKhsbtCd);
        sb.append(", knUpThbriCd = ");
        sb.append(knUpThbriCd);
        sb.append(", knUpTmaskFlg = ");
        sb.append(knUpTmaskFlg);
        sb.append(", knUpMaskFlg = ");
        sb.append(knUpMaskFlg);
        sb.append(", knUpDelivFlg = ");
        sb.append(knUpDelivFlg);
        sb.append(", knUpTaioFlg = ");
        sb.append(knUpTaioFlg);
        sb.append(", knUpMacroFlg = ");
        sb.append(knUpMacroFlg);
        sb.append(", knDnFlg = ");
        sb.append(knDnFlg);
        sb.append(", knDnValue = ");
        sb.append(knDnValue);
        sb.append(", knDnKhsbtCd = ");
        sb.append(knDnKhsbtCd);
        sb.append(", knDnThbriCd = ");
        sb.append(knDnThbriCd);
        sb.append(", knDnTmaskFlg = ");
        sb.append(knDnTmaskFlg);
        sb.append(", knDnMaskFlg = ");
        sb.append(knDnMaskFlg);
        sb.append(", knDnDelivFlg = ");
        sb.append(knDnDelivFlg);
        sb.append(", knDnTaioFlg = ");
        sb.append(knDnTaioFlg);
        sb.append(", knDnMacroFlg = ");
        sb.append(knDnMacroFlg);
        sb.append(", hzUpFlg = ");
        sb.append(hzUpFlg);
        sb.append(", hzUpValue = ");
        sb.append(hzUpValue);
        sb.append(", hzUpKhsbtCd = ");
        sb.append(hzUpKhsbtCd);
        sb.append(", hzUpThbriCd = ");
        sb.append(hzUpThbriCd);
        sb.append(", hzUpTmaskFlg = ");
        sb.append(hzUpTmaskFlg);
        sb.append(", hzUpMaskFlg = ");
        sb.append(hzUpMaskFlg);
        sb.append(", hzUpDelivFlg = ");
        sb.append(hzUpDelivFlg);
        sb.append(", hzUpTaioFlg = ");
        sb.append(hzUpTaioFlg);
        sb.append(", hzUpMacroFlg = ");
        sb.append(hzUpMacroFlg);
        sb.append(", hzDnFlg = ");
        sb.append(hzDnFlg);
        sb.append(", hzDnValue = ");
        sb.append(hzDnValue);
        sb.append(", hzDnKhsbtCd = ");
        sb.append(hzDnKhsbtCd);
        sb.append(", hzDnThbriCd = ");
        sb.append(hzDnThbriCd);
        sb.append(", hzDnTmaskFlg = ");
        sb.append(hzDnTmaskFlg);
        sb.append(", hzDnMaskFlg = ");
        sb.append(hzDnMaskFlg);
        sb.append(", hzDnDelivFlg = ");
        sb.append(hzDnDelivFlg);
        sb.append(", hzDnTaioFlg = ");
        sb.append(hzDnTaioFlg);
        sb.append(", hzDnMacroFlg = ");
        sb.append(hzDnMacroFlg);
        sb.append(", oid = ");
        sb.append(oid);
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
 * $Log: EsKeisokuBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

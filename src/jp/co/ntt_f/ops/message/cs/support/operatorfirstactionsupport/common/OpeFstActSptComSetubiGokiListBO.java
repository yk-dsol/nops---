package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要]  設備・号器一覧リストBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 胡　佳平  初版
 */
public class OpeFstActSptComSetubiGokiListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptComSetubiGokiListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設置フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;
    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;
    /**
     * 監視装置ＩＤです。
     */
    private String sotiID = null;
    /**
     * 監視装置名称（共有＋個別）です。
     */
    private String sotNm = null;
    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;
    /**
     * 装置群ＣＤです。
     */
    private int sotignCd = NullValueConstants.INT_NULL;
    /**
     * 装置種別群ＣＤです。
     */
    private int sotisbtCd = NullValueConstants.INT_NULL;
    /**
     * 設備・号器（絞込み用）です。
     */
    private String filterSetubiGoki = null;
    /**
     * 設備・号器（表示用）（監視装置名称共有＋個別＋号器）です。
     */
    private String dispSetubiGoki = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptComSetubiGokiListBO() {
        super();
    }
    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 一覧表示項目。</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }
    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 一覧表示項目。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }
    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiID() {
        return sotiID;
    }
    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiID 監視装置ＩＤ
     */
    public void setSotiID(String newSotiID) {
        sotiID = newSotiID;
    }
    /**
     * <p>[概 要]  監視装置名称（共有＋個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 一覧表示項目、絞込みで使用。</p>
     * @return  監視装置名称（共有＋個別）
     */
    public String getSotNm() {
        return sotNm;
    }
    /**
     * <p>[概 要]  監視装置名称（共有＋個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 一覧表示項目、絞込みで使用。</p>
     * @param newSotNm  監視装置名称（共有＋個別）
     */
    public void setSotNm(String newSotNm) {
        sotNm = newSotNm;
    }
    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 一覧表示項目。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() {
        return floorCd;
    }
    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 一覧表示項目。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }
    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }
    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }
     /**
     * <p>[概 要] 装置群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 一覧表示項目。</p>
     * @return 装置群ＣＤ
     */
    public int getSotignCd() {
        return sotignCd;
    }
    /**
     * <p>[概 要] 装置群ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 一覧表示項目。</p>
     * @param newSotignCd 装置群ＣＤ
     */
    public void setSotignCd(int newSotignCd) {
        sotignCd = newSotignCd;
    }
            /**
     * <p>[概 要] 装置種別群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 一覧表示項目。</p>
     * @return 装置種別群ＣＤ
     */
    public int getSotisbtCd() {
        return sotisbtCd;
    }
    /**
     * <p>[概 要] 装置種別群ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 一覧表示項目。</p>
     * @param newSotisbtCd 装置種別群ＣＤ
     */
    public void setSotisbtCd(int newSotisbtCd) {
        sotisbtCd = newSotisbtCd;
    }
    /**
     * <p>[概 要] 設備・号器（絞込み用）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器（絞込み用）
     */
    public String getFilterSetubiGoki() {
        return filterSetubiGoki;
    }
    /**
     * <p>[概 要] 設備・号器（絞込み用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFilterSetubiGoki 設備・号器（絞込み用）
     */
    public void setFilterSetubiGoki(String newFilterSetubiGoki) {
        filterSetubiGoki = newFilterSetubiGoki;
    }
    /**
     * <p>[概 要] 設備・号器（表示用）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器（表示用）
     */
    public String getDispSetubiGoki() {
        return dispSetubiGoki;
    }
    /**
     * <p>[概 要] 設備・号器（表示用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDispSetubiGoki 設備・号器（表示用）
     */
    public void setDispSetubiGoki(String newDispSetubiGoki) {
        dispSetubiGoki = newDispSetubiGoki;
    }
}

/*
 * $Log: OpeFstActSptComSetubiGokiListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl;


/**
 * <p>[概 要] 一般設備遠隔制御画面起動時の引渡パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IGeneralEquipRemoteCtrlReceParamCP {

    /**
     * 履歴情報格納変数です。
     */
    static final String rcsid = "$Id: IGeneralEquipRemoteCtrlReceParamCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    String getBillId();


    /**
     * <p>[概 要] ビル読み仮名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名称
     */
    String getBillKnm();


    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    String getBillNm();


    /**
     * <p>[概 要] ビルランクＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    int getBlrankCd();


    /**
     * <p>[概 要] ビルランク名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称
     */
    String getBlrankNm();


    /**
     * <p>[概 要] 制御用会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用会社名称
     */
    String getCtrlCompNm();


    /**
     * <p>[概 要] 制御用部署名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用部署名称
     */
    String getCtrlUserBumnNm();


    /**
     * <p>[概 要] 制御用ユーザＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用ユーザＩＤ
     */
    String getCtrlUserId();


    /**
     * <p>[概 要] 制御用担当者名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御用担当者名称
     */
    String getCtrlUserNm();


    /**
     * <p>[概 要] 県域ＣＤ（県域支店ＣＤ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ＣＤ（県域支店ＣＤ）
     */
    int getEigyoCd();


    /**
     * <p>[概 要] 県域名称（県域支店名称）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域名称（県域支店名称）
     */
    String getEigyoNm();


    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    int getFloorCd();


    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    String getFloorNm();


    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    int getGoki();


    /**
     * <p>[概 要] 機器品名ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    long getKikiCd();


    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    int getOpssbtCd();


    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    int getScCd();


    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    String getScNm();


    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（ビル）
     */
    int getSisnkaiCd1();


    /**
     * <p>[概 要] 資産管理会社ＣＤ（設備）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（設備）
     */
    int getSisnkaiCd2();


    /**
     * <p>[概 要] 資産管理会社名称（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル）
     */
    String getSisnkaiNm1();


    /**
     * <p>[概 要] 資産管理会社名称（設備）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（設備）
     */
    String getSisnkaiNm2();


    /**
     * <p>[概 要] エリアＣＤ（ブロック支店ＣＤ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアＣＤ（ブロック支店ＣＤ）
     */
    int getSitenCd();


    /**
     * <p>[概 要] エリア名称（ブロック支店名称）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリア名称（ブロック支店名称）
     */
    String getSitenNm();


    /**
     * <p>[概 要] 設備群ＣＤ（装置群ＣＤ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群ＣＤ（装置群ＣＤ）
     */
    int getSotignCd();


    /**
     * <p>[概 要] 設備群名称（装置群名称）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群名称（装置群名称）
     */
    String getSotignNm();


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    String getSotiId();


    /**
     * <p>[概 要] 装置区分ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置区分ＣＤ
     */
    int getSotikbnCd();


    /**
     * <p>[概 要] 監視装置名称（共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有）
     */
    String getSotNm1();


    /**
     * <p>[概 要] 監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    String getSotNm2();
}


/*
 * $Log: IGeneralEquipRemoteCtrlReceParamCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
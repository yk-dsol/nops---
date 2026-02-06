package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import java.sql.Timestamp;

/**
 * <p>[概 要] 対応分類・アラーム作成ウィザードの設定条件情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/17 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/17 鄭 宰奉 初版
 */
public class TaioubunruiSysalmSetJoEnBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaioubunruiSysalmSetJoEnBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 共通です。
     */
    public static final int JOKBN_COMMON = 0;
    /**
     * ビル別です。
     */
    public static final int JOKBN_BILL = 1;
    /**
     * 装置別です。
     */
    public static final int JOKBN_SOTI = 2;
    /**
     * 対応分類別です。
     */
    public static final int JOKBN_TAIOU = 3;
    /**
     * 対応分類条件管理ID／アラーム設定条件管理IDです。
     */
    private long recId = NullValueConstants.LONG_NULL;
    /**
     * 対応分類条件ID／アラーム設定条件IDです。
     */
    private long jokenId  = NullValueConstants.LONG_NULL;
    /**
     * 対応分類条件名称／アラーム設定条件名称です。
     */
    private String jokenNm = null;
    /**
     * 対応分類CD(int)／アラームID(long)です。
     */
    private long taioubunruiCdAlmId = NullValueConstants.LONG_NULL;
    /**
     * 条件区分です。
     */
    private int jokenKbn = NullValueConstants.INT_NULL;
    /**
     * ビル資産管理会社CD（ウィザード条件設定）です。
     */
    private int sisnkaiBillCdw = NullValueConstants.INT_NULL;
    /**
     * 装置資産管理会社CD（ウィザード条件設定）です。
     */
    private int sisnkaiSotCdw = NullValueConstants.INT_NULL;
    /**
     * 装置群CD（ウィザード条件設定）です。
     */
    private int sotignCdw = NullValueConstants.INT_NULL;
    /**
     * 装置種別群CD（ウィザード条件設定）です。
     */
    private int sotisbtCdw = NullValueConstants.INT_NULL;
    /**
     * ビルID（ウィザード条件設定）です。
     */
    private String billIdw = null;
    /**
     * 監視装置ID（ウィザード条件設定）です。
     */
    private String sotiIdw = null;
    /**
     * 警報種別CD（ウィザード条件設定）です。
     */
    private int keihousbtCdw = NullValueConstants.INT_NULL;
    /**
     * 警報内容CD（ウィザード条件設定）です。
     */
    private int keihouCdw = NullValueConstants.INT_NULL;
    /**
     * 警報識別CD（ウィザード条件設定）です。
     */
    private int keihoSibtCdw = NullValueConstants.INT_NULL;
    /**
     * 警報識別詳細CD（ウィザード条件設定）です。
     */
    private int keihoSistCdw = NullValueConstants.INT_NULL;
    /**
     * 対応分類CD（ウィザード条件設定）です。
     */
    private int taioubunruiCdw = NullValueConstants.INT_NULL;
    /**
     * レコード更新日時です。
     */
    private Timestamp recTimestamp = null;
    /**
     * レコード更新者です。
     */
    private String recUpdateId = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TaioubunruiSysalmSetJoEnBO() {
        super();
    }

    /**
     * <p>[概 要] ビルID（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID（ウィザード条件設定）
     */
    public String getBillIdw() {
        return billIdw;
    }
    /**
     * <p>[概 要] ビルID（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillIdw ビルID（ウィザード条件設定）
     */
    public void setBillIdw(String newBillIdw) {
        this.billIdw = newBillIdw;
    }
    /**
     * <p>[概 要] 対応分類条件ID／アラーム設定条件IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類条件ID／アラーム設定条件ID
     */
    public long getJokenId() {
        return jokenId;
    }
    /**
     * <p>[概 要] 対応分類条件ID／アラーム設定条件IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJokenId 対応分類条件ID／アラーム設定条件ID
     */
    public void setJokenId(long newJokenId) {
        this.jokenId = newJokenId;
    }
    /**
     * <p>[概 要] 条件区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 条件区分
     */
    public int getJokenKbn() {
        return jokenKbn;
    }
    /**
     * <p>[概 要] 条件区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJokenKbn 条件区分
     */
    public void setJokenKbn(int newJokenKbn) {
        this.jokenKbn = newJokenKbn;
    }
    /**
     * <p>[概 要] 対応分類条件名称／アラーム設定条件名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類条件名称／アラーム設定条件名称
     */
    public String getJokenNm() {
        return jokenNm;
    }
    /**
     * <p>[概 要] 対応分類条件名称／アラーム設定条件名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJokenNm 対応分類条件名称／アラーム設定条件名称
     */
    public void setJokenNm(String newJokenNm) {
        this.jokenNm = newJokenNm;
    }
    /**
     * <p>[概 要] 警報内容CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD（ウィザード条件設定）
     */
    public int getKeihouCdw() {
        return keihouCdw;
    }
    /**
     * <p>[概 要] 警報内容CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCdw 警報内容CD（ウィザード条件設定）
     */
    public void setKeihouCdw(int newKeihouCdw) {
        this.keihouCdw = newKeihouCdw;
    }
    /**
     * <p>[概 要] 警報種別CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD（ウィザード条件設定）
     */
    public int getKeihousbtCdw() {
        return keihousbtCdw;
    }
    /**
     * <p>[概 要] 警報種別CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCdw 警報種別CD（ウィザード条件設定）
     */
    public void setKeihousbtCdw(int newKeihousbtCdw) {
        this.keihousbtCdw = newKeihousbtCdw;
    }
    /**
     * <p>[概 要] 警報識別CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD（ウィザード条件設定）
     */
    public int getKeihoSibtCdw() {
        return keihoSibtCdw;
    }
    /**
     * <p>[概 要] 警報識別CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCdw 警報識別CD（ウィザード条件設定）
     */
    public void setKeihoSibtCdw(int newKeihoSibtCdw) {
        this.keihoSibtCdw = newKeihoSibtCdw;
    }
    /**
     * <p>[概 要] 警報識別詳細CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD（ウィザード条件設定）
     */
    public int getKeihoSistCdw() {
        return keihoSistCdw;
    }
    /**
     * <p>[概 要] 警報識別詳細CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCdw 警報識別詳細CD（ウィザード条件設定）
     */
    public void setKeihoSistCdw(int newKeihoSistCdw) {
        this.keihoSistCdw = newKeihoSistCdw;
    }
    /**
     * <p>[概 要] 対応分類条件管理ID／アラーム設定条件管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類条件管理ID／アラーム設定条件管理ID
     */
    public long getRecId() {
        return recId;
    }
    /**
     * <p>[概 要] 対応分類条件管理ID／アラーム設定条件管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecId 対応分類条件管理ID／アラーム設定条件管理ID
     */
    public void setRecId(long newRecId) {
        this.recId = newRecId;
    }
    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Timestamp getRecTimestamp() {
        return recTimestamp;
    }
    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Timestamp newRecTimestamp) {
        this.recTimestamp = newRecTimestamp;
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
        this.recUpdateId = newRecUpdateId;
    }
    /**
     * <p>[概 要] ビル資産管理会社CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社CD（ウィザード条件設定）
     */
    public int getSisnkaiBillCdw() {
        return sisnkaiBillCdw;
    }
    /**
     * <p>[概 要] ビル資産管理会社CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBillCdw ビル資産管理会社CD（ウィザード条件設定）
     */
    public void setSisnkaiBillCdw(int newSisnkaiBillCdw) {
        this.sisnkaiBillCdw = newSisnkaiBillCdw;
    }
    /**
     * <p>[概 要] 装置資産管理会社CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置資産管理会社CD（ウィザード条件設定）
     */
    public int getSisnkaiSotCdw() {
        return sisnkaiSotCdw;
    }
    /**
     * <p>[概 要] 装置資産管理会社CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSotCdw 装置資産管理会社CD（ウィザード条件設定）
     */
    public void setSisnkaiSotCdw(int newSisnkaiSotCdw) {
        this.sisnkaiSotCdw = newSisnkaiSotCdw;
    }
    /**
     * <p>[概 要] 装置群CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群CD（ウィザード条件設定）
     */
    public int getSotignCdw() {
        return sotignCdw;
    }
    /**
     * <p>[概 要] 装置群CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCdw 装置群CD（ウィザード条件設定）
     */
    public void setSotignCdw(int newSotignCdw) {
        this.sotignCdw = newSotignCdw;
    }
    /**
     * <p>[概 要] 監視装置ID（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID（ウィザード条件設定）
     */
    public String getSotiIdw() {
        return sotiIdw;
    }
    /**
     * <p>[概 要] 監視装置ID（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdw 監視装置ID（ウィザード条件設定）
     */
    public void setSotiIdw(String newSotiIdw) {
        this.sotiIdw = newSotiIdw;
    }
    /**
     * <p>[概 要] 装置種別群CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置種別群CD（ウィザード条件設定）
     */
    public int getSotisbtCdw() {
        return sotisbtCdw;
    }
    /**
     * <p>[概 要] 装置種別群CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtCdw 装置種別群CD（ウィザード条件設定）
     */
    public void setSotisbtCdw(int newSotisbtCdw) {
        this.sotisbtCdw = newSotisbtCdw;
    }
    /**
     * <p>[概 要] 対応分類CD／アラームIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD／アラームID
     */
    public long getTaioubunruiCdAlmId() {
        return taioubunruiCdAlmId;
    }
    /**
     * <p>[概 要] 対応分類CD／アラームIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCdAlmId 対応分類CD／アラームID
     */
    public void setTaioubunruiCdAlmId(long newTaioubunruiCdAlmId) {
        this.taioubunruiCdAlmId = newTaioubunruiCdAlmId;
    }
    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public int getTaioubunruiCdw() {
        return taioubunruiCdw;
    }
    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCdw 対応分類CD
     */
    public void setTaioubunruiCdw(int newTaioubunruiCdw) {
        this.taioubunruiCdw = newTaioubunruiCdw;
    }
    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append(super.toString());
        sb.append(", ");                                   //
        sb.append("recId = ");                             //
        sb.append(recId);                                  // 対応分類条件管理ID／アラーム設定条件管理ID
        sb.append(", ");                                   //
        sb.append("jokenId = ");                           //
        sb.append(jokenId);                                // 対応分類条件ID／アラーム設定条件ID
        sb.append(", ");                                   //
        sb.append("jokenNm = ");                           //
        sb.append(jokenNm);                                // 対応分類条件名称／アラーム設定条件名称
        sb.append(", ");                                   //
        sb.append("taioubunruiCdAlmId = ");                //
        sb.append(taioubunruiCdAlmId);                     // 対応分類CD(int)／アラームID(long)
        sb.append(", ");                                   //
        sb.append("jokenKbn = ");                          //
        sb.append(jokenKbn);                               // 条件区分
        sb.append(", ");                                   //
        sb.append("sisnkaiBillCdw = ");                    //
        sb.append(sisnkaiBillCdw);                         // ビル資産管理会社CD（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("sisnkaiSotCdw = ");                     //
        sb.append(sisnkaiSotCdw);                          // 装置資産管理会社CD（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("sotignCdw = ");                         //
        sb.append(sotignCdw);                              // 装置群CD（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("sotisbtCdw = ");                        //
        sb.append(sotisbtCdw);                             // 装置種別群CD（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("billIdw = ");                           //
        sb.append(billIdw);                                // ビルID（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("sotiIdw = ");                           //
        sb.append(sotiIdw);                                // 監視装置ID（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("keihousbtCdw = ");                      //
        sb.append(keihousbtCdw);                           // 警報種別CD（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("keihouCdw = ");                         //
        sb.append(keihouCdw);                              // 警報内容CD（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("keihoSibtCdw = ");                      //
        sb.append(keihoSibtCdw);                           // 警報識別CD（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("keihoSistCdw = ");                      //
        sb.append(keihoSistCdw);                           // 警報識別詳細CD（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("taioubunruiCdw = ");                    //
        sb.append(taioubunruiCdw);                         // 対応分類CD（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("recTimestamp = ");                      //
        sb.append(recTimestamp);                           // レコード更新日時
        sb.append(", ");                                   //
        sb.append("recUpdateId = ");                       //
        sb.append(recUpdateId);                            // レコード更新者

        return sb.toString();
    }
}

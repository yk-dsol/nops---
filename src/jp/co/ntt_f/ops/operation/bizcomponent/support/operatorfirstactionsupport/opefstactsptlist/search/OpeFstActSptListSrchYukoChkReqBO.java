package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.search;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] オペレータ初動サポート一覧・有効性判定チェック要求BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/31 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/31 平山 剛士 初版
 */
public class OpeFstActSptListSrchYukoChkReqBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchYukoChkReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルID（ウィザード条件設定）です。
     */
    private String billIdw = null;
    /**
     * 監視装置ID（ウィザード条件設定）です。
     */
    private String sotiIdw = null;
    /**
     * 装置群CD（ウィザード条件設定）です。
     */
    private int sotignCdw = NullValueConstants.INT_NULL;
    /**
     * 装置種別群CD（ウィザード条件設定）です。
     */
    private int sotisbtCdw = NullValueConstants.INT_NULL;
    /**
     * 装置資産管理会社CD（ウィザード条件設定）です。
     */
    private int sisnkaiSotCdw = NullValueConstants.INT_NULL;
    /**
     * 警報内容CD（ウィザード条件設定）です。
     */
    private int keihouCdw = NullValueConstants.INT_NULL;
    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;
    /**
     * 警報識別CDです。
     */
    private int keihouSibtCd = NullValueConstants.INT_NULL;
    /**
     * 警報識別詳細CDです。
     */
    private int keihouSistCd = NullValueConstants.INT_NULL;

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
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }
    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        this.keihousbtCd = newKeihousbtCd;
    }
    /**
     * <p>[概 要] 警報内容CDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 警報内容CD
     */
    public int getKeihouCdw() {
        return keihouCdw;
    }
    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeihouCdw 警報内容CD
     */
    public void setKeihouCdw(int newKeihouCdw) {
        this.keihouCdw = newKeihouCdw;
    }
    /**
     * <p>[概 要] 警報識別CDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 警報識別CD
     */
    public int getKeihouSibtCd() {
        return keihouSibtCd;
    }
    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeihouSibtCd 警報識別CD
     */
    public void setKeihouSibtCd(int newKeihouSibtCd) {
        this.keihouSibtCd = newKeihouSibtCd;
    }
    /**
     * <p>[概 要] 警報識別詳細CDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 警報識別詳細CD
     */
    public int getKeihouSistCd() {
        return keihouSistCd;
    }
    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeihouSistCd 警報識別詳細CD
     */
    public void setKeihouSistCd(int newKeihouSistCd) {
        this.keihouSistCd = newKeihouSistCd;
    }
}
/*
 * $Log: OpeFstActSptListSrchYukoChkReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

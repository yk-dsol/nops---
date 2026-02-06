package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 資産管理会社コンボリストの情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 鄭 宰奉 初版
 */
public class OpeFstActSptComSisnkaiComboBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptComSisnkaiComboBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;
    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiNm = null;
    /**
     * 業拡用組織フラグです。
     */
    private int gykFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptComSisnkaiComboBO() {
        super();
    }
    /**
     * <p>[概 要] 業拡用組織フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡用組織フラグ
     */
    public int getGykFlg() {
        return gykFlg;
    }
    /**
     * <p>[概 要] 業拡用組織フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGykFlg 業拡用組織フラグ
     */
    public void setGykFlg(int newGykFlg) {
        this.gykFlg = newGykFlg;
    }
    /**
     * <p>[概 要] 資産管理会社CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }
    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        this.sisnkaiCd = newSisnkaiCd;
    }
    /**
     * <p>[概 要] 資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称
     */
    public String getSisnkaiNm() {
        return sisnkaiNm;
    }
    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {
        this.sisnkaiNm = newSisnkaiNm;
    }
}

/*
 * $Log: OpeFstActSptComSisnkaiComboBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

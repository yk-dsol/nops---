package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 遠隔制御項目番号の存在チェック条件格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class SeigyoKomokuCheckBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeigyoKomokuCheckBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＲＥ／装置識別フラグです。
     */
    private String reConctFlag = null;

    /**
     * 要求管理ＩＤです。
     */
    private String youkyukId = null;

    /**
     * 遠隔制御項目番号です。
     */
    private String seigyoKomoku = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SeigyoKomokuCheckBO() {

    }


    /**
     * <p>[概 要] ＲＥ／装置識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ／装置識別フラグ
     */
    public String getReConctFlag() {

        return reConctFlag;
    }


    /**
     * <p>[概 要] ＲＥ／装置識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReConctFlag ＲＥ／装置識別フラグ
     */
    public void setReConctFlag(String newReConctFlag) {

        reConctFlag = newReConctFlag;
    }


    /**
     * <p>[概 要] 遠隔制御項目番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目番号
     */
    public String getSeigyoKomoku() {

        return seigyoKomoku;
    }


    /**
     * <p>[概 要] 遠隔制御項目番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoKomoku 遠隔制御項目番号
     */
    public void setSeigyoKomoku(String newSeigyoKomoku) {

        seigyoKomoku = newSeigyoKomoku;
    }


    /**
     * <p>[概 要] 要求管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ＩＤ
     */
    public String getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 要求管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ＩＤ
     */
    public void setYoukyukId(String newYoukyukId) {

        youkyukId = newYoukyukId;
    }
}

/*
 * $Log: SeigyoKomokuCheckBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


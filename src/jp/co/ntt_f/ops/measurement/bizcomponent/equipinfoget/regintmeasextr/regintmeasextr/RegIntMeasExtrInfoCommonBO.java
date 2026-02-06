package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.regintmeasextr.regintmeasextr;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.RegIntMeasExtrInfoBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpRegIntMeasExtrInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.RegIntMeasExtrInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.SnmpRegIntMeasExtrInfoGroup;

/**
 * <p>[概 要] 定間隔計測採取情報電文とSNMP定間隔計測採取情報電文の共通項目クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class RegIntMeasExtrInfoCommonBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasExtrInfoCommonBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 個人ユーザIDです。
     */
    private String personalUserId;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * 採取時刻です。
     */
    private String clockInfo;

    /**
     * エラーコードです。
     */
    private String errCd;

    /**
     * 計測間隔です。
     */
    private int measInterval = NullValueConstants.INT_NULL;

    /**
     * 繰り返し部のリストです。
     */
    private RegIntMeasExtrInfoCommonGroup[] groupList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 定間隔計測採取情報電文項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg 定間隔計測採取情報電文
     */
    public RegIntMeasExtrInfoCommonBO(RegIntMeasExtrInfoBO msg) {

        userId = msg.getUserId();
        personalUserId = msg.getPersonalUserId().getValue();
        billId = msg.getBillId().getValue();
        xferId = msg.getXferId().getValue();
        clockInfo = msg.getClockInfo().getValue();
        errCd = msg.getErrCd().toDBValue();
        measInterval = msg.getMeasInterval().getValue();
        int groupCnt = msg.getGroupList().size();
        groupList = new RegIntMeasExtrInfoCommonGroup[groupCnt];
        for (int i = 0; i < groupCnt; i++) {
            groupList[i] = new RegIntMeasExtrInfoCommonGroup
                           ((RegIntMeasExtrInfoGroup)msg.getGroupList().get(i));
        }
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] SNMP定間隔計測採取情報電文項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg SNMP定間隔計測採取情報電文
     */
    public RegIntMeasExtrInfoCommonBO(SnmpRegIntMeasExtrInfoBO msg) {

        userId = msg.getUserId();
        personalUserId = msg.getPersonalUserId().getValue();
        billId = msg.getBillId().getValue();
        clockInfo = msg.getClockInfo().getValue();
        errCd = msg.getErrCd().toDBValue();
        measInterval = msg.getMeasInterval().getValue();
        int groupCnt = msg.getGroupList().size();
        groupList = new RegIntMeasExtrInfoCommonGroup[groupCnt];
        for (int i = 0; i < groupCnt; i++) {
            groupList[i] = new RegIntMeasExtrInfoCommonGroup
                           ((SnmpRegIntMeasExtrInfoGroup)msg.getGroupList().get(i));
        }

    }

    /**
     * <p>[概 要] ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] 個人ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人ユーザID
     */
    public String getPersonalUserId() {
        return personalUserId;
    }

    /**
     * <p>[概 要] 個人ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserId 個人ユーザID
     */
    public void setPersonalUserId(String newPersonalUserId) {
        personalUserId = newPersonalUserId;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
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
     * <p>[概 要] 採取時刻を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 採取時刻
     */
    public String getClockInfo() {
        return clockInfo;
    }

    /**
     * <p>[概 要] 採取時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newClockInfo 採取時刻
     */
    public void setClockInfo(String newClockInfo) {
        clockInfo = newClockInfo;
    }

    /**
     * <p>[概 要] エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーコード
     */
    public String getErrCd() {
        return errCd;
    }

    /**
     * <p>[概 要] エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCode エラーコード
     */
    public void setErrCd(String newErrorCode) {
        errCd = newErrorCode;
    }

    /**
     * <p>[概 要] 計測間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測間隔
     */
    public int getMeasInterval() {
        return measInterval;
    }

    /**
     * <p>[概 要] 計測間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasInterval 計測間隔
     */
    public void setMeasInterval(int newMeasInterval) {
        measInterval = newMeasInterval;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部のリスト
     */
    public RegIntMeasExtrInfoCommonGroup[] getGroupList() {
        return groupList;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroupList 繰り返し部のリスト
     */
    public void setGroupList(RegIntMeasExtrInfoCommonGroup[] newGroupList) {
        groupList = newGroupList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("userId = ");
        sb.append(userId);
        sb.append(", personalUserId = ");
        sb.append(personalUserId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", clockInfo = ");
        sb.append(clockInfo);
        sb.append(", errCd = ");
        sb.append(errCd);
        sb.append(", measInterval = ");
        sb.append(measInterval);
        sb.append(", groupList = ");
        if (groupList != null) {
            sb.append("{");
            for (int i = 0; i < groupList.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(groupList[i]);
            }
            sb.append("}");
        } else {
            sb.append(groupList);
        }

        return sb.toString();

    }

    /**
     * <p>[概 要] 共通項目の繰り返し部を表現します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 藤本 薫
     */
    class RegIntMeasExtrInfoCommonGroup {

        /**
         * 監視装置IDです。
         */
        private String sotiId;

        /**
         * 計測内容CDです。
         */
        private int keisokuCd = NullValueConstants.INT_NULL;

        /**
         * 計測単位CDです。
         */
        private int keisokutaniCd = NullValueConstants.INT_NULL;

        /**
         * 計測端子種別CDです。
         */
        private int keisokutansisbtCd = NullValueConstants.INT_NULL;

        /**
         * 計測値です。
         */
        private BigDecimal keisoku;

        /**
         * 計測値エラーコードです。
         */
        private int keisokuErrCd = NullValueConstants.INT_NULL;

        /**
         * 極性です。
         */
        private String kyokusei;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 定間隔計測採取情報電文繰り返し項目をコピーします。</p>
         * <p>[備 考] 特にありません。</p>
         * @param group 定間隔計測採取情報電文繰り返し部分
         */
        public RegIntMeasExtrInfoCommonGroup(RegIntMeasExtrInfoGroup group) {

            sotiId = group.getSotiId().getValue();
            keisokuCd = group.getKeisokuCd().getValue();
            keisokutaniCd = group.getKeisokutaniCd().getValue();
            keisokutansisbtCd = group.getKeisokutansisbtCd().getValue();
            if (group.getKeisoku().getValue() == null) {
                keisoku = null;
            } else {
                keisoku = new BigDecimal(group.getKeisoku().getValue());
            }
            keisokuErrCd = group.getKeisokuErrCd().getValue();
            kyokusei = group.getKyokusei().getValue();
        }

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] SNMP定間隔計測採取情報電文繰り返し項目をコピーします。</p>
         * <p>[備 考] 特にありません。</p>
         * @param group SNMP定間隔計測採取情報電文繰り返し部分
         */
        public RegIntMeasExtrInfoCommonGroup(SnmpRegIntMeasExtrInfoGroup group) {

            sotiId = group.getSotiId().getValue();
            keisokuCd = group.getKeisokuCd().getValue();
            keisokutaniCd = group.getKeisokutaniCd().getValue();
            keisokutansisbtCd = group.getKeisokutansisbtCd().getValue();
            if (group.getKeisoku().getValue() == null) {
                keisoku = null;
            } else {
                keisoku = new BigDecimal(group.getKeisoku().getValue());
            }
            keisokuErrCd = group.getKeisokuErrCd().getValue();
            kyokusei = group.getKyokusei().getValue();
        }

        /**
         * <p>[概 要] 監視装置IDを取得します。</p>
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
         * <p>[概 要] 計測内容CDを取得します。</p>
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
         * <p>[概 要] 計測単位CDを取得します。</p>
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
         * <p>[概 要] 計測端子種別CDを取得します。</p>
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
         * <p>[概 要] 計測値を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 計測値
         */
        public BigDecimal getKeisoku() {
            return keisoku;
        }

        /**
         * <p>[概 要] 計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeisoku 計測値
         */
        public void setKeisoku(BigDecimal newKeisoku) {
            keisoku = newKeisoku;
        }

        /**
         * <p>[概 要] 計測値エラーコードを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 計測値エラーコード
         */
        public int getKeisokuErrCd() {
            return keisokuErrCd;
        }

        /**
         * <p>[概 要] 計測値エラーコードを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeisokuErrCd 計測値エラーコード
         */
        public void setKeisokuErrCd(int newKeisokuErrCd) {
            keisokuErrCd = newKeisokuErrCd;
        }

        /**
         * <p>[概 要] 極性を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 極性
         */
        public String getKyokusei() {
            return kyokusei;
        }

        /**
         * <p>[概 要] 極性を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKyokusei 極性
         */
        public void setKyokusei(String newKyokusei) {
            kyokusei = newKyokusei;
        }

        /**
         * <p>[概 要] オブジェクトの文字列表現を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return オブジェクトの文字列表現
         */
        public String toString() {

            StringBuffer sb = new StringBuffer();

            sb.append("{");
            sb.append("sotiId = ");
            sb.append(sotiId);
            sb.append(", keisokuCd = ");
            sb.append(keisokuCd);
            sb.append(", keisokutaniCd = ");
            sb.append(keisokutaniCd);
            sb.append(", keisokutansisbtCd = ");
            sb.append(keisokutansisbtCd);
            sb.append(", keisoku = ");
            sb.append(keisoku);
            sb.append(", keisokuErrCd = ");
            sb.append(keisokuErrCd);
            sb.append(", kyokusei = ");
            sb.append(kyokusei);
            sb.append("}");

            return sb.toString();

        }
    }
}

/*
 * $Log: RegIntMeasExtrInfoCommonBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
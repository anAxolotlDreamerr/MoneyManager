package net.wind.dbc;
import java.sql.Connection;
import java.util.Properties;

/**
 * 获取数据库连接的标准
 * @author Chris Winston
 */
public interface ConnectionProvider {
    /**
     *需在项目代码src目录下创建resource/datebase/dev.xml用于存放连接数据库的所需信息
     *建议使用Properties类读取dev.xml文件,dev.xml中建议包含db.url,db.user,db.password
     * @return 若果连接成功就返回该连接
     * @throws RuntimeException 如果出现任何未连接成功的异常则抛出RuntimeException并添加说明,如"配置文件未找到: database/dev.xml","dev.xml文件错误","连接错误"等
     */
    Connection newConnection()throws RuntimeException;

    /**
     * 由于子类实例一但创建所有字段便固定了,为了能使dev.xml动态更新需设计fresh()方法
     * @return 如果刷新成功则返回true,如果刷新失败则返回false
     */
    boolean fresh();
}

